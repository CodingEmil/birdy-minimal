package dev.birdy.minimal;

import android.content.Context;
import android.content.pm.PackageManager;

import java.util.LinkedHashMap;
import java.util.Map;

// Names the user gave apps ("Umbenennen…"), by app key. Saved as one line per app: key TAB name.
// Keys of uninstalled apps stay saved, like pins, so a name survives a reinstall.
final class AppNames {
    static final String KEY = "names";

    private AppNames() {}

    static Map<String, String> parse(String saved) {
        Map<String, String> names = new LinkedHashMap<>();
        for (String line : saved.split("\n")) {
            String[] parts = line.split("\t");
            if (parts.length == 2 && !parts[0].isEmpty() && !parts[1].isEmpty()) names.put(parts[0], parts[1]);
        }
        return names;
    }

    static String serialize(Map<String, String> names) {
        StringBuilder out = new StringBuilder();
        for (Map.Entry<String, String> e : names.entrySet()) {
            if (out.length() > 0) out.append('\n');
            out.append(e.getKey()).append('\t').append(e.getValue());
        }
        return out.toString();
    }

    // What the screens about a whole app (limits, block, session) call it: the name the user gave it, else its own,
    // or the package name when it is not installed.
    static String of(Context context, String pkg) {
        String saved = context.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE).getString(KEY, "");
        for (Map.Entry<String, String> e : parse(saved).entrySet()) {
            if (e.getKey().startsWith(pkg + "/")) return e.getValue();
        }
        try {
            PackageManager pm = context.getPackageManager();
            return pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString();
        } catch (PackageManager.NameNotFoundException e) {
            return pkg;
        }
    }

    // Tabs and line breaks would break the saved format.
    static String clean(String name) { return name.replaceAll("[\\t\\r\\n]+", " ").trim(); }
}
