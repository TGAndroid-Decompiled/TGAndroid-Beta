package defpackage;

import android.view.View;
public final class w98 implements View.OnLongClickListener {
    public final byte a;
    public final nb8 b;

    public w98(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                if (nb8Var.x0(true)) {
                    return false;
                }
                by5 I = by5.I(nb8Var.D0.w, nb8Var.v0, view);
                I.b(2131232124, of6.M0(2131748553, null), new t98(nb8Var, (byte) 6), false);
                if (nb8Var.E3 > 0) {
                    z = true;
                }
                I.l(2131231793, of6.M0(2131748552, null), new t98(nb8Var, (byte) 7), z);
                I.Y(5);
                I.f0 = true;
                I.c0();
                return true;
            default:
                nb8Var.F0.j(nb8Var.x0(false));
                return true;
        }
    }
}
