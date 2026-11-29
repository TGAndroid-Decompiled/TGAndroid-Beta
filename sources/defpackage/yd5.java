package defpackage;

import android.view.View;
public final class yd5 implements ur4, fe, st7 {
    public final byte a;
    public final le5 b;

    public yd5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        int i = hm.H0(t5dVar, false).d;
        le5 le5Var = this.b;
        le5Var.n0 = i;
        d91 d91Var = le5Var.G;
        if (d91Var != null) {
            d91Var.setPadding(0, 0, 0, i);
        }
        le5Var.l0();
        le5Var.j0();
        return t5d.b;
    }

    @Override
    public final void a(int i) {
        le5 le5Var = this.b;
        le5Var.b.a(Math.min(i, le5Var.d0));
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 1:
                le5Var.s0();
                return;
            default:
                le5Var.finishFragment();
                return;
        }
    }
}
