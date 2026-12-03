package defpackage;

import android.view.View;
public final class x98 implements View.OnLongClickListener {
    public final byte a;
    public final ob8 b;

    public x98(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                if (ob8Var.x0(true)) {
                    return false;
                }
                dy5 I = dy5.I(ob8Var.D0.w, ob8Var.v0, view);
                I.b(2131232124, qf6.M0(2131748553, null), new u98(ob8Var, (byte) 6), false);
                if (ob8Var.E3 > 0) {
                    z = true;
                }
                I.l(2131231793, qf6.M0(2131748552, null), new u98(ob8Var, (byte) 7), z);
                I.Y(5);
                I.f0 = true;
                I.c0();
                return true;
            default:
                ob8Var.F0.j(ob8Var.x0(false));
                return true;
        }
    }
}
