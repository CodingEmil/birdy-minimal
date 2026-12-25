package dev.birdy.minimal;

import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Foreground time per app today, from Android's usage events (needs "Nutzungsdatenzugriff"),
// and the checks for the two grants strict mode needs.
final class Usage {
    static final int RESUMED = 1, PAUSED = 2, SCREEN_OFF = 16, STOPPED = 23, SHUTDOWN = 26, STARTUP = 27; // UsageEvents.Event types

    static Clock clock = Clock.systemDefaultZone(); // replaced in tests

    private Usage() {}

    static long now() { return clock.millis(); }

    static long startOfDay() {
        return LocalDate.now(clock).atStartOfDay(clock.getZone()).toInstant().toEpochMilli();
    }

    // What the clock on the wall shows, not the time passed since midnight: those differ on the two days the clocks change.
    static long msOfDay() { return LocalTime.now(clock).toNanoOfDay() / 1_000_000; }

    // One usage event, reduced to what the sum needs.
    interface Event {
        int type();
        String pkg();
        String cls();
        long time();
    }

    // Time pkg spent in front between from and now. An app counts as in front while any of its activities is
    // resumed. The events may start before from: an app still open from yesterday counts from midnight on. A pause
    // without a resume means the app was open since before the first event.
    static long foregroundMs(Iterable<Event> events, String pkg, long from, long now) {
        Set<String> resumed = new HashSet<>(), seen = new HashSet<>();
        long total = 0, since = -1, last = from;
        for (Event e : events) {
            long time = Math.max(from, e.time()); // everything before the window has no length
            long before = last;
            last = time;
            if (e.type() == SCREEN_OFF || e.type() == SHUTDOWN || e.type() == STARTUP) {
                // A start without a shutdown before it: the phone died, some time after the last event it recorded.
                if (since >= 0) total += (e.type() == STARTUP ? before : time) - since;
                since = -1;
                resumed.clear();
                continue;
            }
            if (!pkg.equals(e.pkg())) continue;
            if (e.type() == RESUMED) {
                if (resumed.isEmpty()) since = time;
                resumed.add(e.cls());
                seen.add(e.cls());
            } else if (e.type() == PAUSED || e.type() == STOPPED) {
                if (resumed.remove(e.cls())) {
                    if (resumed.isEmpty() && since >= 0) { total += time - since; since = -1; }
                } else if (e.type() == PAUSED && !seen.contains(e.cls()) && resumed.isEmpty()) {
                    total += time - from; // open since before the window
                }
                seen.add(e.cls());
            }
        }
        if (since >= 0) total += now - since;
        return Math.max(0, total);
    }

    // Today's foreground time of pkg; 0 without usage access.
    static long todayMs(Context context, String pkg) { return new Today(context).ms(pkg); }

    // One look at today's events, for asking about several apps without reading them again for each.
    static final class Today {
        static final long BEFORE = 6 * 60 * Limits.MINUTE; // how far before midnight to look for an app still open since then
        private final long from = startOfDay(), now = now();
        private final List<Event> events;

        Today(Context context) { events = hasUsageAccess(context) ? events(context, from - BEFORE, now) : new ArrayList<>(); }

        long ms(String pkg) { return foregroundMs(events, pkg, from, now); }
    }

    private static List<Event> events(Context context, long from, long to) {
        UsageEvents raw = context.getSystemService(UsageStatsManager.class).queryEvents(from, to);
        List<Event> events = new ArrayList<>();
        while (raw != null && raw.hasNextEvent()) {
            UsageEvents.Event e = new UsageEvents.Event();
            raw.getNextEvent(e);
            int type = e.getEventType();
            long time = e.getTimeStamp();
            String p = e.getPackageName(), c = e.getClassName();
            events.add(new Event() {
                @Override public int type() { return type; }
                @Override public String pkg() { return p; }
                @Override public String cls() { return c; }
                @Override public long time() { return time; }
            });
        }
        return events;
    }

    // Package of the activity that resumed last within the past window ms, or null (also without usage access).
    static String lastResumed(Context context, long window) {
        if (!hasUsageAccess(context)) return null;
        long now = now();
        UsageEvents raw = context.getSystemService(UsageStatsManager.class).queryEvents(now - window, now + 1);
        String pkg = null;
        long latest = Long.MIN_VALUE;
        while (raw != null && raw.hasNextEvent()) {
            UsageEvents.Event e = new UsageEvents.Event();
            raw.getNextEvent(e);
            if (e.getEventType() == RESUMED && e.getTimeStamp() >= latest) {
                latest = e.getTimeStamp();
                pkg = e.getPackageName();
            }
        }
        return pkg;
    }

    @SuppressWarnings("deprecation")
    static boolean hasUsageAccess(Context context) {
        AppOpsManager ops = context.getSystemService(AppOpsManager.class);
        int mode = Build.VERSION.SDK_INT >= 29
                ? ops.unsafeCheckOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), context.getPackageName())
                : ops.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), context.getPackageName());
        return mode == AppOpsManager.MODE_ALLOWED;
    }

    static boolean strictModeOn(Context context) {
        String enabled = Settings.Secure.getString(context.getContentResolver(), Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        if (TextUtils.isEmpty(enabled)) return false;
        ComponentName me = new ComponentName(context, BlockService.class);
        for (String s : enabled.split(":")) {
            ComponentName c = ComponentName.unflattenFromString(s);
            if (me.equals(c)) return true;
        }
        return false;
    }

    // Everything the rules of one app look at, right now.
    static Limits.Moment moment(Context context, Limits.AppLimit limit) {
        long used = limit.dailyMinutes > 0 ? todayMs(context, limit.pkg) : 0;
        long[] session = session(context, limit.pkg);
        return new Limits.Moment(used, msOfDay(), now(), session[0], session[1]);
    }

    // The decision shared by the launcher and the accessibility service; null when allowed.
    static Limits.Block check(Context context, Limits.AppLimit limit) {
        if (limit == null) return null;
        return limit.check(moment(context, limit));
    }

    // Sessions: one line per app, package TAB planned end TAB end of the pause after it TAB start (epoch ms).
    // Returned as {end, pause end, start}. Lines from before the session bar have no start: 0.
    static long[] session(Context context, String pkg) {
        for (String line : prefs(context).getString("sessions", "").split("\n")) {
            String[] p = line.split("\t");
            if (p.length >= 3 && p[0].equals(pkg)) {
                try {
                    return new long[] {Long.parseLong(p[1]), Long.parseLong(p[2]), p.length > 3 ? Long.parseLong(p[3]) : 0};
                } catch (NumberFormatException e) {
                    break;
                }
            }
        }
        return new long[] {0, 0, 0};
    }

    // Starts a session of the given length now; the pause follows it. Lines of finished pauses are dropped.
    static void startSession(Context context, Limits.AppLimit limit, int minutes) {
        long now = now(), end = now + minutes * Limits.MINUTE, pauseEnd = end + limit.pauseMinutes * Limits.MINUTE;
        StringBuilder out = new StringBuilder(limit.pkg + "\t" + end + "\t" + pauseEnd + "\t" + now);
        for (String line : prefs(context).getString("sessions", "").split("\n")) {
            String[] p = line.split("\t");
            if (p.length < 3 || p[0].equals(limit.pkg)) continue;
            try {
                if (Long.parseLong(p[2]) > now || Long.parseLong(p[1]) > now) out.append('\n').append(line);
            } catch (NumberFormatException ignored) {
            }
        }
        prefs(context).edit().putString("sessions", out.toString()).apply();
    }

    private static android.content.SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE);
    }

    static Limits load(Context context) {
        return Limits.parse(context.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE).getString("limits", ""));
    }

    static void save(Context context, Limits limits) {
        context.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE).edit().putString("limits", limits.serialize()).apply();
    }
}
