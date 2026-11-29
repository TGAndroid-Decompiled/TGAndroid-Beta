package defpackage;

import android.app.Activity;
public final class zg2 extends uz4 {
    public final hh2 m1;

    public zg2(hh2 hh2Var, Activity activity, hh2 hh2Var2) {
        super(activity, hh2Var2);
        this.m1 = hh2Var;
    }

    @Override
    public final void F0() {
        hh2 hh2Var = this.m1;
        hh2Var.getMessagesController().Q(hh2Var.getParentActivity(), hh2Var.n, hh2Var, new yc1(this, (byte) 29));
    }
}
