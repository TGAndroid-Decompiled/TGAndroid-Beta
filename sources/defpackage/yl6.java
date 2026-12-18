package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class yl6 implements Runnable {
    public final byte a;
    public final am6 b;

    public yl6(am6 am6Var, byte b) {
        this.a = b;
        this.b = am6Var;
    }

    @Override
    public final void run() {
        zt8 zt8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        am6 am6Var = this.b;
        switch (b) {
            case 0:
                zt8 zt8Var2 = am6Var.a;
                if (zt8Var2 != null) {
                    zt8Var2.e();
                    return;
                }
                return;
            default:
                kub kubVar = am6Var.c;
                if (kubVar != null && am6Var.M() && (zt8Var = am6Var.a) != null && zt8Var.c == 0 && (launchActivity = LaunchActivity.L1) != null && Settings.canDrawOverlays(launchActivity)) {
                    kubVar.S();
                    return;
                }
                return;
        }
    }
}
