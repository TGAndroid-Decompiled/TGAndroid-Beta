package defpackage;

import android.content.Context;
public abstract class yu1 extends eg9 implements igb {
    public final gw1 g3;

    public yu1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(context, ew1Var);
        this.g3 = gw1Var;
    }

    @Override
    public final void b(int[] iArr) {
        gw1 gw1Var = this.g3;
        iArr[0] = ((int) gw1Var.R9) - bm.M(4.0f);
        iArr[1] = qs9.f(3.0f, gw1Var.A0.getPaddingBottom(), gw1Var.A0.getMeasuredHeight());
    }
}
