package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class yg6 implements Runnable {
    public final byte a;
    public final ah6 b;

    public yg6(ah6 ah6Var, byte b) {
        this.a = b;
        this.b = ah6Var;
    }

    @Override
    public final void run() {
        po8 po8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ah6 ah6Var = this.b;
        switch (b) {
            case 0:
                po8 po8Var2 = ah6Var.a;
                if (po8Var2 != null) {
                    po8Var2.e();
                    return;
                }
                return;
            default:
                lmb lmbVar = ah6Var.c;
                if (lmbVar != null && ah6Var.H() && (po8Var = ah6Var.a) != null && po8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    lmbVar.S();
                    return;
                }
                return;
        }
    }
}
