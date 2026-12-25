package dev.birdy.minimal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

// How much of today's limit is used: a thin line along the bottom of a row, white for the used part. As the row's
// background it needs no view of its own.
final class UsageBar extends Drawable {
    static final int HEIGHT_DP = 3, GAP_DP = 8;

    final float used; // 0 to 1; visible to tests
    private final float height;
    private final int empty;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private UsageBar(Context context, float used) {
        this.used = Math.max(0, Math.min(1, used));
        height = HEIGHT_DP * context.getResources().getDisplayMetrics().density;
        empty = context.getColor(R.color.line);
    }

    // Draws the bar under the row's text; limitMinutes 0 takes it away again.
    static void show(View row, long usedMs, int limitMinutes) {
        boolean on = limitMinutes > 0;
        row.setBackground(on ? new UsageBar(row.getContext(), usedMs / (float) (limitMinutes * Limits.MINUTE)) : null);
        float dp = row.getResources().getDisplayMetrics().density;
        row.setPaddingRelative(row.getPaddingStart(), row.getPaddingTop(), row.getPaddingEnd(), on ? Math.round((HEIGHT_DP + GAP_DP) * dp) : 0);
    }

    @Override
    public void draw(Canvas canvas) {
        Rect b = getBounds();
        float top = b.bottom - height, radius = height / 2;
        paint.setColor(empty);
        canvas.drawRoundRect(b.left, top, b.right, b.bottom, radius, radius, paint);
        if (used == 0) return;
        paint.setColor(Color.WHITE);
        canvas.drawRoundRect(b.left, top, b.left + Math.max(height, b.width() * used), b.bottom, radius, radius, paint);
    }

    @Override public void setAlpha(int alpha) {}

    @Override public void setColorFilter(ColorFilter filter) {}

    @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }
}
