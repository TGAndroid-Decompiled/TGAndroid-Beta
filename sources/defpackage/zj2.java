package defpackage;

import android.app.Activity;
public final class zj2 extends a95 {
    public final hk2 l1;

    public zj2(hk2 hk2Var, Activity activity, hk2 hk2Var2) {
        super(activity, hk2Var2);
        this.l1 = hk2Var;
    }

    @Override
    public final void A0() {
        hk2 hk2Var = this.l1;
        hk2Var.getMessagesController().Q(hk2Var.getParentActivity(), hk2Var.n, hk2Var, new ue1(this, (byte) 28));
    }
}
