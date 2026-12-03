package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class yd6 implements Runnable {
    public final byte a;
    public final ae6 b;

    public yd6(ae6 ae6Var, byte b) {
        this.a = b;
        this.b = ae6Var;
    }

    @Override
    public final void run() {
        rj8 rj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ae6 ae6Var = this.b;
        switch (b) {
            case 0:
                rj8 rj8Var2 = ae6Var.a;
                if (rj8Var2 != null) {
                    rj8Var2.e();
                    return;
                }
                return;
            default:
                gib gibVar = ae6Var.c;
                if (gibVar != null && ae6Var.N() && (rj8Var = ae6Var.a) != null && rj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    gibVar.S();
                    return;
                }
                return;
        }
    }
}
