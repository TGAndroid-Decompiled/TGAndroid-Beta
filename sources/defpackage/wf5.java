package defpackage;

import android.app.Activity;
public final class wf5 extends i86 {
    public final xf5 O2;

    public wf5(xf5 xf5Var, xf5 xf5Var2, Activity activity, int i, int i2, rtb rtbVar) {
        super(i, i2, rtbVar, activity, xf5Var2);
        this.O2 = xf5Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override
    public final void i0() {
        this.O2.C0 = false;
    }
}
