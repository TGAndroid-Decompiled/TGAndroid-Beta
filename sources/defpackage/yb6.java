package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class yb6 implements Runnable {
    public final byte a;
    public final ac6 b;

    public yb6(ac6 ac6Var, byte b) {
        this.a = b;
        this.b = ac6Var;
    }

    @Override
    public final void run() {
        xg8 xg8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ac6 ac6Var = this.b;
        switch (b) {
            case 0:
                xg8 xg8Var2 = ac6Var.a;
                if (xg8Var2 != null) {
                    xg8Var2.e();
                    return;
                }
                return;
            default:
                lfb lfbVar = ac6Var.c;
                if (lfbVar != null && ac6Var.P() && (xg8Var = ac6Var.a) != null && xg8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    lfbVar.S();
                    return;
                }
                return;
        }
    }
}
