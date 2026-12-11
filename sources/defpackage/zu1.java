package defpackage;

import android.content.Context;
public abstract class zu1 extends ye9 implements seb {
    public final hw1 g3;

    public zu1(hw1 hw1Var, Context context, fw1 fw1Var) {
        super(context, fw1Var);
        this.g3 = hw1Var;
    }

    @Override
    public final void b(int[] iArr) {
        hw1 hw1Var = this.g3;
        iArr[0] = ((int) hw1Var.R9) - am.M(4.0f);
        iArr[1] = gp9.f(3.0f, hw1Var.A0.getPaddingBottom(), hw1Var.A0.getMeasuredHeight());
    }
}
