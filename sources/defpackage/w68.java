package defpackage;

import android.view.View;
public final class w68 implements View.OnLongClickListener {
    public final byte a;
    public final m88 b;

    public w68(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                if (m88Var.v0(true)) {
                    return false;
                }
                gv5 I = gv5.I(m88Var.t0.w, m88Var.l0, view);
                I.b(2131232124, sc6.M0(2131748556, null), new t68(m88Var, (byte) 6), false);
                if (m88Var.u3 > 0) {
                    z = true;
                }
                I.l(2131231793, sc6.M0(2131748555, null), new t68(m88Var, (byte) 7), z);
                I.Y(5);
                I.f0 = true;
                I.c0();
                return true;
            default:
                m88Var.v0.j(m88Var.v0(false));
                return true;
        }
    }
}
