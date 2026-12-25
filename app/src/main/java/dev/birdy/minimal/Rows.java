package dev.birdy.minimal;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

// Settings pages are columns of rows (links and switches), most with a grey explanation below (style Birdy.RowHint).
// The explanation belongs to the row: it sits close below, tapping it taps the row, and the row dims with it.
final class Rows {
    private static final String HINT = "rowhint";

    private Rows() {}

    @SuppressLint("ClickableViewAccessibility") // the touch listener only shows the press, the click goes through performClick()
    static void join(View page) {
        if (!(page instanceof ViewGroup)) return;
        ViewGroup group = (ViewGroup) page;
        float dp = page.getResources().getDisplayMetrics().density;
        TextView row = null;
        for (int i = 0; i < group.getChildCount(); i++) {
            View child = group.getChildAt(i);
            join(child);
            if (HINT.equals(child.getTag()) && row != null) {
                TextView target = row;
                target.setMinHeight(0); // the two together are tall enough to tap
                target.setPaddingRelative(target.getPaddingStart(), Math.round(12 * dp), target.getPaddingEnd(), Math.round(3 * dp));
                child.setOnClickListener(v -> target.performClick());
                child.setOnTouchListener((v, e) -> {
                    int action = e.getActionMasked();
                    if (action == MotionEvent.ACTION_DOWN) target.setPressed(true);
                    else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) target.setPressed(false);
                    return false;
                });
                child.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_YES); // still read out on its own
            }
            row = child instanceof TextView && child.isClickable() && !HINT.equals(child.getTag()) ? (TextView) child : null;
        }
    }
}
