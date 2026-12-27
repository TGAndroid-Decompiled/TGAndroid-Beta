package defpackage;

import android.window.OnBackInvokedCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class ye6 implements OnBackInvokedCallback {
    public final LaunchActivity a;

    public ye6(LaunchActivity launchActivity) {
        this.a = launchActivity;
    }

    public final void onBackInvoked() {
        boolean S1 = an.S1();
        LaunchActivity launchActivity = this.a;
        if (S1) {
            launchActivity.onBackPressed();
        } else if (!launchActivity.e0(true)) {
        } else {
            ActionBarLayout actionBarLayout = launchActivity.s0;
            if (actionBarLayout != null) {
                if (!actionBarLayout.m1) {
                    actionBarLayout.F();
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
