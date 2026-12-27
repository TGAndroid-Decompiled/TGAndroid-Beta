package defpackage;

import android.view.View;
public final class yk1 implements View.OnClickListener {
    public final byte a;
    public final fl1 b;

    public yk1(fl1 fl1Var, byte b) {
        this.a = b;
        this.b = fl1Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        fl1 fl1Var = this.b;
        switch (b) {
            case 0:
                fl1Var.n0(view);
                return;
            case 1:
                e06 e06Var = fl1Var.w;
                if (fl1Var.y != null) {
                    z = true;
                } else {
                    z = false;
                }
                e06Var.n(z, new vk1(fl1Var, (byte) 1), new n1(fl1Var, (byte) 11), 0);
                fl1Var.N.I(0);
                fl1Var.N.L(43);
                fl1Var.h.d();
                return;
            case 2:
                if (!fl1Var.n0) {
                    fl1Var.s0();
                    return;
                } else if (fl1Var.e0) {
                    fl1Var.e0 = false;
                    fl1Var.u0();
                    return;
                } else {
                    return;
                }
            default:
                if (!fl1Var.e0) {
                    fl1Var.e0 = true;
                    fl1Var.u0();
                    return;
                }
                return;
        }
    }
}
