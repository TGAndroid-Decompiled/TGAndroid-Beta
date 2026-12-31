package defpackage;

import android.content.Context;
public abstract class wt1 extends rb9 implements z8b {
    public final wu1 i3;

    public wt1(wu1 wu1Var, Context context, uu1 uu1Var) {
        super(context, uu1Var);
        this.i3 = wu1Var;
    }

    @Override
    public final void b(int[] iArr) {
        wu1 wu1Var = this.i3;
        iArr[0] = ((int) wu1Var.Y9) - pm.M(4.0f);
        iArr[1] = dd8.e(3.0f, wu1Var.E0.getPaddingBottom(), wu1Var.E0.getMeasuredHeight());
    }
}
