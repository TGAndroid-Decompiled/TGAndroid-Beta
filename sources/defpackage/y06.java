package defpackage;

import android.view.View;
public final class y06 implements View.OnClickListener {
    public final byte a;
    public final y16 b;

    public y06(y16 y16Var, byte b) {
        this.a = b;
        this.b = y16Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y16 y16Var = this.b;
        switch (b) {
            case 0:
                if (y16Var.J0) {
                    y16Var.t0(null, true);
                    return;
                } else {
                    y16Var.E0(0);
                    return;
                }
            case 1:
                int i = y16Var.W0;
                y16Var.E0(1);
                y16Var.postDelayed(new c16(y16Var, (byte) 1), 350L);
                m16 m16Var = new m16(y16Var, y16Var.getContext(), y16Var.G1);
                y16Var.Q1 = m16Var;
                m16Var.u1 = new f16(y16Var);
                m16Var.E0(new l22(y16Var, (byte) 4));
                m16Var.setOnDismissListener(new h16(y16Var, m16Var, i, (byte) 0));
                m16Var.show();
                y16Var.q0(true);
                return;
            case 2:
                y16Var.g0();
                m8 m8Var = y16Var.H1;
                if (m8Var != null && m8Var.isShowing()) {
                    y16Var.H1.d(true);
                    return;
                }
                return;
            case 3:
                y16Var.n0();
                return;
            default:
                y16Var.E0(2);
                if (!(y16Var.I0 instanceof sqb)) {
                    y16Var.f0(true);
                    return;
                }
                return;
        }
    }
}
