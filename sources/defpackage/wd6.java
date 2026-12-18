package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class wd6 implements View.OnAttachStateChangeListener {
    public final LaunchActivity a;

    public wd6(LaunchActivity launchActivity) {
        this.a = launchActivity;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        LaunchActivity launchActivity = this.a;
        launchActivity.getWindowManager().addCrossWindowBlurEnabledListener(launchActivity.g1);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        LaunchActivity launchActivity = this.a;
        launchActivity.getWindowManager().removeCrossWindowBlurEnabledListener(launchActivity.g1);
    }
}
