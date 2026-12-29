package defpackage;

import android.content.Context;
public final class xs1 extends fw1 {
    public final yv1 Q;

    public xs1(yv1 yv1Var, Context context, ule uleVar, ur1 ur1Var, kn0 kn0Var) {
        super(context, uleVar, ur1Var, kn0Var);
        this.Q = yv1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        cmi cmiVar = this.Q.Sd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        cmiVar.s(3, z, z2);
    }
}
