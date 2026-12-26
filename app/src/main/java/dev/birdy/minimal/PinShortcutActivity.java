package dev.birdy.minimal;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.os.Bundle;
import android.widget.Toast;

// Handles android.content.pm.action.CONFIRM_PIN_SHORTCUT so Chrome (and other apps) can install
// PWAs and website shortcuts while Birdy is the default launcher.
public class PinShortcutActivity extends Activity {
    private AlertDialog dialog;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LauncherApps launcherApps = getSystemService(LauncherApps.class);
        LauncherApps.PinItemRequest request = launcherApps == null ? null : launcherApps.getPinItemRequest(getIntent());
        if (request == null || !request.isValid()
                || request.getRequestType() != LauncherApps.PinItemRequest.REQUEST_TYPE_SHORTCUT) {
            finish();
            return;
        }
        ShortcutInfo info = request.getShortcutInfo();
        if (info == null) {
            finish();
            return;
        }
        String label = MainActivity.shortcutLabel(info);
        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle("„" + label + "“ hinzufügen?")
                .setMessage("Erscheint in deiner App-Liste.")
                .setNegativeButton("Abbrechen", null)
                .setPositiveButton("Hinzufügen", (d, which) -> {
                    if (request.isValid() && request.accept()) {
                        Toast.makeText(this, "„" + label + "“ hinzugefügt", Toast.LENGTH_SHORT).show();
                    }
                });
        dialog = Dialogs.show(builder);
        dialog.setOnDismissListener(d -> finish());
    }

    @Override
    protected void onDestroy() {
        if (dialog != null && dialog.isShowing()) dialog.dismiss();
        super.onDestroy();
    }
}
