package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class zs7 implements Runnable {
    public final byte a;
    public final bt7 b;
    public final long c;

    public zs7(bt7 bt7Var, long j, byte b) {
        this.a = b;
        this.b = bt7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bt7 bt7Var = this.b;
        switch (b) {
            case 0:
                bt7Var.a.presentFragment(hw1.ha(j));
                return;
            case 1:
                bt7Var.a.presentFragment(ProfileActivity.b3(j));
                return;
            default:
                ms7 ms7Var = bt7Var.a;
                Activity parentActivity = ms7Var.getParentActivity();
                int i = jwb.uj;
                ewb ewbVar = bt7Var.b;
                e41 v = m41.v(parentActivity, ms7Var, null, 1, this.c, 1, jwb.w0(i, ewbVar), jwb.w0(jwb.wj, ewbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
