package defpackage;

import android.content.Context;
public final class wy3 extends i14 {
    public final zy3 g0;

    public wy3(zy3 zy3Var, Context context, ewb ewbVar) {
        super(context, ewbVar, false, false, false, true, 0, null, jwb.w0(jwb.v6, ewbVar), false);
        this.g0 = zy3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        cz3 cz3Var;
        zy3 zy3Var = this.g0;
        py3 py3Var = zy3Var.b;
        yy3 yy3Var = zy3Var.c;
        dz3 dz3Var = zy3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (dz3Var != null && (cz3Var = dz3Var.h) != null) {
            if (cz3Var.getSelectedCategory() != null) {
                int i4 = py3.r3;
                py3Var.G1(0, 0);
                dz3Var.h.P1(null);
            }
            dz3Var.h.N1();
            dz3Var.b();
        }
        if (yy3Var != null) {
            yy3Var.D(null);
        }
        while (true) {
            if (i3 < yy3Var.E.size()) {
                i2 = yy3Var.E.keyAt(i3);
                if (yy3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = zy3Var.n;
            if (f >= 0.0f) {
                paddingTop = py3Var.getPaddingTop();
            } else {
                f = zy3Var.b();
                zy3Var.n = f;
                paddingTop = py3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - am.M(102.0f);
            int i5 = py3.r3;
            py3Var.G1(i2, M);
        }
        return true;
    }
}
