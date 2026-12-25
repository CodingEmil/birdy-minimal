package dev.birdy.minimal;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.window.OnBackInvokedDispatcher;

// What the two screens that cover an app (BlockActivity, SessionActivity) share: every way out leads to the home
// screen, never into the app behind them.
final class Cover {
    private Cover() {}

    // Android 16 no longer calls onBackPressed() for apps targeting it; without a callback, Back would just close the
    // screen and show the blocked app. Below Android 13 the activities still override onBackPressed().
    static void backGoesHome(Activity cover) {
        if (Build.VERSION.SDK_INT >= 33) {
            cover.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    OnBackInvokedDispatcher.PRIORITY_DEFAULT, () -> goHome(cover));
        }
    }

    static void goHome(Activity cover) {
        cover.startActivity(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        cover.finish();
    }

    // The content rises a little and fades in, so the screen arrives calmly instead of popping over the app.
    static void reveal(View content) {
        content.animate().cancel();
        content.setAlpha(0f);
        content.setTranslationY(16 * content.getResources().getDisplayMetrics().density);
        content.animate().alpha(1f).translationY(0f).setDuration(320).setInterpolator(new DecelerateInterpolator(2f)).start();
    }
}
