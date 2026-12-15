package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class zt7 implements Runnable {
    public final byte a;
    public final bu7 b;
    public final long c;

    public zt7(bu7 bu7Var, long j, byte b) {
        this.a = b;
        this.b = bu7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bu7 bu7Var = this.b;
        switch (b) {
            case 0:
                bu7Var.a.presentFragment(gw1.da(j));
                return;
            case 1:
                bu7Var.a.presentFragment(ProfileActivity.b3(j));
                return;
            default:
                mt7 mt7Var = bu7Var.a;
                Activity parentActivity = mt7Var.getParentActivity();
                int i = cyb.oj;
                yxb yxbVar = bu7Var.b;
                e41 v = m41.v(parentActivity, mt7Var, null, 1, this.c, 1, cyb.u0(i, yxbVar), cyb.u0(cyb.qj, yxbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
