package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class zr7 implements Runnable {
    public final byte a;
    public final bs7 b;
    public final long c;

    public zr7(bs7 bs7Var, long j, byte b) {
        this.a = b;
        this.b = bs7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bs7 bs7Var = this.b;
        switch (b) {
            case 0:
                bs7Var.a.presentFragment(bw1.ga(j));
                return;
            case 1:
                bs7Var.a.presentFragment(ProfileActivity.Q2(j));
                return;
            default:
                lr7 lr7Var = bs7Var.a;
                Activity parentActivity = lr7Var.getParentActivity();
                int i = lvb.wj;
                hvb hvbVar = bs7Var.b;
                u31 v = c41.v(parentActivity, lr7Var, null, 1, this.c, 1, lvb.v0(i, hvbVar), lvb.v0(lvb.yj, hvbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
