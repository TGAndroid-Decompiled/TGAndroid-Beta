package defpackage;

import android.content.Context;
public final class xs1 extends mw1 {
    public final gw1 N;

    public xs1(gw1 gw1Var, Context context, nvb nvbVar, rr1 rr1Var, nm0 nm0Var) {
        super(context, nvbVar, rr1Var, nm0Var);
        this.N = gw1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        ktf ktfVar = this.N.Gd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        ktfVar.s(3, z, z2);
    }
}
