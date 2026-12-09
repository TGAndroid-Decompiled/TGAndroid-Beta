package defpackage;

import android.content.Context;
public final class yy3 extends k14 {
    public final bz3 g0;

    public yy3(bz3 bz3Var, Context context, iwb iwbVar) {
        super(context, iwbVar, false, false, false, true, 0, null, nwb.w0(nwb.v6, iwbVar), false);
        this.g0 = bz3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        ez3 ez3Var;
        bz3 bz3Var = this.g0;
        ry3 ry3Var = bz3Var.b;
        az3 az3Var = bz3Var.c;
        fz3 fz3Var = bz3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (fz3Var != null && (ez3Var = fz3Var.h) != null) {
            if (ez3Var.getSelectedCategory() != null) {
                int i4 = ry3.r3;
                ry3Var.G1(0, 0);
                fz3Var.h.P1(null);
            }
            fz3Var.h.N1();
            fz3Var.b();
        }
        if (az3Var != null) {
            az3Var.D(null);
        }
        while (true) {
            if (i3 < az3Var.E.size()) {
                i2 = az3Var.E.keyAt(i3);
                if (az3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = bz3Var.n;
            if (f >= 0.0f) {
                paddingTop = ry3Var.getPaddingTop();
            } else {
                f = bz3Var.b();
                bz3Var.n = f;
                paddingTop = ry3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - bm.M(102.0f);
            int i5 = ry3.r3;
            ry3Var.G1(i2, M);
        }
        return true;
    }
}
