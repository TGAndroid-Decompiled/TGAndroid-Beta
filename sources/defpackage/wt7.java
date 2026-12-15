package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class wt7 implements Runnable {
    public final byte a;
    public final yt7 b;
    public final long c;

    public wt7(yt7 yt7Var, long j, byte b) {
        this.a = b;
        this.b = yt7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yt7 yt7Var = this.b;
        switch (b) {
            case 0:
                yt7Var.a.presentFragment(gw1.da(j));
                return;
            case 1:
                yt7Var.a.presentFragment(ProfileActivity.b3(j));
                return;
            default:
                jt7 jt7Var = yt7Var.a;
                Activity parentActivity = jt7Var.getParentActivity();
                int i = vxb.oj;
                rxb rxbVar = yt7Var.b;
                e41 v = m41.v(parentActivity, jt7Var, null, 1, this.c, 1, vxb.u0(i, rxbVar), vxb.u0(vxb.qj, rxbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
