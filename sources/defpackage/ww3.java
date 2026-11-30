package defpackage;

import android.content.Context;
public final class ww3 extends jz3 {
    public final ax3 g0;

    public ww3(ax3 ax3Var, Context context, trb trbVar) {
        super(context, trbVar, false, false, false, true, 0, null, xrb.v0(xrb.v6, trbVar), false);
        this.g0 = ax3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        dx3 dx3Var;
        ax3 ax3Var = this.g0;
        pw3 pw3Var = ax3Var.b;
        zw3 zw3Var = ax3Var.c;
        ex3 ex3Var = ax3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (ex3Var != null && (dx3Var = ex3Var.h) != null) {
            if (dx3Var.getSelectedCategory() != null) {
                int i4 = pw3.q3;
                pw3Var.C1(0, 0);
                ex3Var.h.L1(null);
            }
            ex3Var.h.J1();
            ex3Var.b();
        }
        if (zw3Var != null) {
            zw3Var.D(null);
        }
        while (true) {
            if (i3 < zw3Var.E.size()) {
                i2 = zw3Var.E.keyAt(i3);
                if (zw3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = ax3Var.n;
            if (f >= 0.0f) {
                paddingTop = pw3Var.getPaddingTop();
            } else {
                f = ax3Var.b();
                ax3Var.n = f;
                paddingTop = pw3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - hl.M(102.0f);
            int i5 = pw3.q3;
            pw3Var.C1(i2, M);
        }
        return true;
    }
}
