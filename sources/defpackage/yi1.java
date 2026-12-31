package defpackage;

import android.view.View;
public final class yi1 implements View.OnClickListener {
    public final byte a;
    public final ej1 b;

    public yi1(ej1 ej1Var, byte b) {
        this.a = b;
        this.b = ej1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        ej1 ej1Var = this.b;
        switch (b) {
            case 0:
                ej1Var.m0(view);
                return;
            case 1:
                hr5 hr5Var = ej1Var.w;
                if (ej1Var.y == null) {
                    z = false;
                }
                hr5Var.n(z, new vi1(ej1Var, (byte) 0), new n1(ej1Var, (byte) 11), 0);
                ej1Var.N.I(0);
                ej1Var.N.L(43);
                ej1Var.h.d();
                return;
            case 2:
                if (!ej1Var.n0) {
                    ej1Var.r0();
                    return;
                } else if (ej1Var.e0) {
                    ej1Var.e0 = false;
                    ej1Var.t0();
                    return;
                } else {
                    return;
                }
            default:
                if (!ej1Var.e0) {
                    ej1Var.e0 = true;
                    ej1Var.t0();
                    return;
                }
                return;
        }
    }
}
