package dev.birdy.minimal;

import android.app.AlertDialog;
import android.widget.TextView;

// Dialogs with a message. Android fixes the font of that text in its own layout, whatever the theme says, so it is
// set here once the dialog shows; softer than the title, with a little air between the lines.
final class Dialogs {
    private Dialogs() {}

    static AlertDialog show(AlertDialog.Builder builder) {
        AlertDialog dialog = builder.show();
        TextView message = dialog.findViewById(android.R.id.message);
        if (message != null) {
            message.setTypeface(message.getResources().getFont(R.font.outfit));
            message.setFontVariationSettings("'wght' 350");
            message.setTextColor(message.getContext().getColor(R.color.soft));
            message.setLineSpacing(3 * message.getResources().getDisplayMetrics().density, 1f);
        }
        return dialog;
    }
}
