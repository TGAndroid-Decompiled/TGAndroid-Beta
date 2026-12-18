package defpackage;

import android.window.OnBackInvokedCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class yd6 implements OnBackInvokedCallback {
    public final LaunchActivity a;

    public yd6(LaunchActivity launchActivity) {
        this.a = launchActivity;
    }

    public final void onBackInvoked() {
        boolean R1 = cm.R1();
        LaunchActivity launchActivity = this.a;
        if (R1) {
            launchActivity.onBackPressed();
        } else if (!launchActivity.d0(true)) {
        } else {
            ActionBarLayout actionBarLayout = launchActivity.s0;
            if (actionBarLayout != null) {
                if (!actionBarLayout.m1) {
                    actionBarLayout.E();
                    return;
                }
                actionBarLayout.m1 = false;
                actionBarLayout.d(false);
                return;
            }
            launchActivity.onBackPressed();
        }
    }
}
