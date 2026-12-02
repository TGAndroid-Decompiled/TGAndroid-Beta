package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class zd6 implements Runnable {
    public final byte a;
    public final be6 b;

    public zd6(be6 be6Var, byte b) {
        this.a = b;
        this.b = be6Var;
    }

    @Override
    public final void run() {
        sj8 sj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        be6 be6Var = this.b;
        switch (b) {
            case 0:
                sj8 sj8Var2 = be6Var.a;
                if (sj8Var2 != null) {
                    sj8Var2.e();
                    return;
                }
                return;
            default:
                hib hibVar = be6Var.c;
                if (hibVar != null && be6Var.N() && (sj8Var = be6Var.a) != null && sj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    hibVar.S();
                    return;
                }
                return;
        }
    }
}
