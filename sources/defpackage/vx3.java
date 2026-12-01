package defpackage;

import android.content.Context;
public final class vx3 extends g04 {
    public final yx3 g0;

    public vx3(yx3 yx3Var, Context context, ysb ysbVar) {
        super(context, ysbVar, false, false, false, true, 0, null, ctb.v0(ctb.v6, ysbVar), false);
        this.g0 = yx3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        by3 by3Var;
        yx3 yx3Var = this.g0;
        nx3 nx3Var = yx3Var.b;
        xx3 xx3Var = yx3Var.c;
        cy3 cy3Var = yx3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (cy3Var != null && (by3Var = cy3Var.h) != null) {
            if (by3Var.getSelectedCategory() != null) {
                int i4 = nx3.q3;
                nx3Var.F1(0, 0);
                cy3Var.h.O1(null);
            }
            cy3Var.h.M1();
            cy3Var.b();
        }
        if (xx3Var != null) {
            xx3Var.D(null);
        }
        while (true) {
            if (i3 < xx3Var.E.size()) {
                i2 = xx3Var.E.keyAt(i3);
                if (xx3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = yx3Var.n;
            if (f >= 0.0f) {
                paddingTop = nx3Var.getPaddingTop();
            } else {
                f = yx3Var.b();
                yx3Var.n = f;
                paddingTop = nx3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - gl.M(102.0f);
            int i5 = nx3.q3;
            nx3Var.F1(i2, M);
        }
        return true;
    }
}
