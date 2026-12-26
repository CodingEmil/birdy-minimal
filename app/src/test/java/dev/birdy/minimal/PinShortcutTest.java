package dev.birdy.minimal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.robolectric.Shadows.shadowOf;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.LauncherApps;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.os.UserHandle;
import android.widget.ListView;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.GraphicsMode;
import org.robolectric.annotation.Implementation;
import org.robolectric.annotation.Implements;
import org.robolectric.shadows.ShadowAlertDialog;
import org.robolectric.shadows.ShadowLauncherApps;
import org.robolectric.shadows.ShadowPopupMenu;
import org.robolectric.shadows.ShadowToast;

@RunWith(RobolectricTestRunner.class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = 36, qualifiers = "w411dp-h891dp-xxhdpi", shadows = {PinShortcutTest.ShortcutHostLauncherApps.class})
public class PinShortcutTest {
    @Implements(LauncherApps.class)
    public static class ShortcutHostLauncherApps extends ShadowLauncherApps {
        static boolean hostPermission = true;
        static List<ShortcutInfo> pinned = new ArrayList<>();
        static List<String> startedIds = new ArrayList<>();
        static List<String> lastPinnedIds;
        static String lastPinnedPkg;
        static LauncherApps.PinItemRequest nextPinRequest;

        static void clearState() {
            hostPermission = true;
            pinned = new ArrayList<>();
            startedIds = new ArrayList<>();
            lastPinnedIds = null;
            lastPinnedPkg = null;
            nextPinRequest = null;
        }

        @Implementation
        @Override
        protected boolean hasShortcutHostPermission() { return hostPermission; }

        @Implementation
        @Override
        protected List<ShortcutInfo> getShortcuts(LauncherApps.ShortcutQuery query, UserHandle user) {
            if (!hostPermission) throw new SecurityException("no shortcut host permission");
            return new ArrayList<>(pinned);
        }

        @Implementation
        protected void startShortcut(ShortcutInfo shortcut, Rect sourceBounds, Bundle startActivityOptions) {
            startedIds.add(shortcut.getId());
        }

        @Implementation
        protected void pinShortcuts(String packageName, List<String> shortcutIds, UserHandle user) {
            lastPinnedPkg = packageName;
            lastPinnedIds = new ArrayList<>(shortcutIds);
            pinned.removeIf(s -> s.getPackage().equals(packageName) && !shortcutIds.contains(s.getId()));
        }

        @Implementation
        protected LauncherApps.PinItemRequest getPinItemRequest(Intent intent) {
            return nextPinRequest;
        }
    }

    private Context context;
    private SharedPreferences prefs;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();
        prefs = context.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE);
        prefs.edit().clear().commit();
        ShortcutHostLauncherApps.clearState();
    }

    private static void idle() {
        shadowOf(Looper.getMainLooper()).idleFor(Duration.ofSeconds(2));
    }

    private ShortcutInfo chromeShortcut(String id, String label) {
        return new ShortcutInfo.Builder(context, id)
                .setShortLabel(label)
                .setIntent(new Intent(Intent.ACTION_VIEW))
                .build();
    }

    private static List<String> shown(MainActivity a) {
        ListView list = a.findViewById(R.id.list);
        List<String> out = new ArrayList<>();
        for (int i = list.getHeaderViewsCount(); i < list.getCount(); i++) {
            out.add(list.getItemAtPosition(i).toString());
        }
        return out;
    }

    @Test
    public void manifestDeclaresConfirmPinShortcutActivity() {
        Intent intent = new Intent(LauncherApps.ACTION_CONFIRM_PIN_SHORTCUT);
        List<ResolveInfo> resolved = context.getPackageManager().queryIntentActivities(intent, 0);
        boolean found = false;
        for (ResolveInfo info : resolved) {
            if (PinShortcutActivity.class.getName().equals(info.activityInfo.name) && info.activityInfo.exported) {
                found = true;
            }
        }
        assertTrue("PinShortcutActivity must handle CONFIRM_PIN_SHORTCUT", found);
    }

    @Test
    public void pinShortcutActivityFinishesWithoutRequest() {
        ActivityController<PinShortcutActivity> c = Robolectric.buildActivity(
                PinShortcutActivity.class, new Intent(LauncherApps.ACTION_CONFIRM_PIN_SHORTCUT)).setup();
        idle();
        assertTrue(c.get().isFinishing());
    }

    @Test
    public void pinShortcutActivityAcceptsOnConfirm() throws Exception {
        final boolean[] accepted = {false};
        ShortcutInfo shortcut = chromeShortcut("pwa-1", "Squoosh");
        ShortcutHostLauncherApps.nextPinRequest = fakePinRequest(shortcut, () -> {
            accepted[0] = true;
            return true;
        });

        ActivityController<PinShortcutActivity> c = Robolectric.buildActivity(
                PinShortcutActivity.class, new Intent(LauncherApps.ACTION_CONFIRM_PIN_SHORTCUT)).setup();
        idle();

        AlertDialog d = (AlertDialog) ShadowAlertDialog.getLatestAlertDialog();
        assertNotNull(d);
        assertTrue(d.isShowing());
        d.getButton(DialogInterface.BUTTON_POSITIVE).performClick();
        idle();

        assertTrue("request.accept() must be called on confirm", accepted[0]);
        assertEquals("„Squoosh“ hinzugefügt", ShadowToast.getTextOfLatestToast());
        assertTrue(c.get().isFinishing());
    }

    @Test
    public void pinShortcutActivityDoesNotAcceptOnCancel() throws Exception {
        final boolean[] accepted = {false};
        ShortcutInfo shortcut = chromeShortcut("pwa-2", "Excalidraw");
        ShortcutHostLauncherApps.nextPinRequest = fakePinRequest(shortcut, () -> {
            accepted[0] = true;
            return true;
        });

        ActivityController<PinShortcutActivity> c = Robolectric.buildActivity(
                PinShortcutActivity.class, new Intent(LauncherApps.ACTION_CONFIRM_PIN_SHORTCUT)).setup();
        idle();

        AlertDialog d = (AlertDialog) ShadowAlertDialog.getLatestAlertDialog();
        assertNotNull(d);
        d.getButton(DialogInterface.BUTTON_NEGATIVE).performClick();
        idle();

        assertFalse("request.accept() must not be called on cancel", accepted[0]);
        assertTrue(c.get().isFinishing());
    }

    @Test
    public void mainActivityShowsLaunchesAndUnpinsShortcuts() {
        ShortcutInfo one = chromeShortcut("pwa-1", "Squoosh");
        ShortcutInfo two = chromeShortcut("pwa-2", "Excalidraw");
        ShortcutHostLauncherApps.pinned.add(one);
        ShortcutHostLauncherApps.pinned.add(two);

        MainActivity a = Robolectric.buildActivity(MainActivity.class).setup().get();
        idle();

        assertEquals(List.of("Excalidraw", "Squoosh"), shown(a));

        // Tapping launches via LauncherApps.startShortcut.
        ListView list = a.findViewById(R.id.list);
        int pos = list.getHeaderViewsCount() + 1; // "Squoosh"
        list.performItemClick(list.getChildAt(pos), pos, 0);
        idle();
        assertEquals(List.of("pwa-1"), ShortcutHostLauncherApps.startedIds);

        // Long-press shows "Entfernen" instead of App-Info / Deinstallieren and unpins the shortcut.
        list.getOnItemLongClickListener().onItemLongClick(list, list.getChildAt(pos), pos, 0);
        android.widget.PopupMenu popup = ShadowPopupMenu.getLatestPopupMenu();
        android.view.Menu menu = popup.getMenu();
        List<String> titles = new ArrayList<>();
        android.view.MenuItem remove = null;
        for (int i = 0; i < menu.size(); i++) {
            String t = menu.getItem(i).getTitle().toString();
            titles.add(t);
            if ("Entfernen".equals(t)) remove = menu.getItem(i);
        }
        assertNotNull("shortcut menu must offer Entfernen", remove);
        assertFalse(titles.contains("App-Info"));
        assertFalse(titles.contains("Deinstallieren"));

        shadowOf(popup).getOnMenuItemClickListener().onMenuItemClick(remove);
        idle();

        assertEquals(context.getPackageName(), ShortcutHostLauncherApps.lastPinnedPkg);
        assertEquals(Collections.singletonList("pwa-2"), ShortcutHostLauncherApps.lastPinnedIds);
        assertEquals(List.of("Excalidraw"), shown(a));
    }

    @Test
    public void mainActivityDoesNotCrashWithoutShortcutHostPermission() {
        ShortcutHostLauncherApps.hostPermission = false;
        ShortcutHostLauncherApps.pinned.add(chromeShortcut("pwa-1", "Squoosh"));

        MainActivity a = Robolectric.buildActivity(MainActivity.class).setup().get();
        idle();

        assertTrue(shown(a).isEmpty());
    }

    // Builds a real PinItemRequest backed by a minimal IPinItemRequest stub (same way the framework does).
    private static LauncherApps.PinItemRequest fakePinRequest(ShortcutInfo info, java.util.function.BooleanSupplier onAccept) throws Exception {
        Class<?> iface = Class.forName("android.content.pm.IPinItemRequest");
        Object proxy = java.lang.reflect.Proxy.newProxyInstance(
                iface.getClassLoader(),
                new Class<?>[] {iface},
                (p, method, args) -> {
                    switch (method.getName()) {
                        case "isValid": return true;
                        case "accept": return onAccept.getAsBoolean();
                        case "getShortcutInfo": return info;
                        case "getAppWidgetProviderInfo": return null;
                        case "getExtras": return null;
                        default: return null;
                    }
                });
        java.lang.reflect.Constructor<LauncherApps.PinItemRequest> ctor =
                LauncherApps.PinItemRequest.class.getDeclaredConstructor(iface, int.class);
        ctor.setAccessible(true);
        return ctor.newInstance(proxy, LauncherApps.PinItemRequest.REQUEST_TYPE_SHORTCUT);
    }
}
