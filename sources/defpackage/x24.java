package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class x24 extends ac5 {
    public final o54 Q;

    public x24(o54 o54Var) {
        super(5);
        this.Q = o54Var;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        int n0 = super.n0(i, yj2Var, bh9Var);
        o54 o54Var = this.Q;
        if (n0 != 0 && o54Var.E0.getScrollState() == 1) {
            o54Var.Y1 = false;
            o54Var.Z();
        }
        if (o54Var.U0 == null) {
            h34 h34Var = new h34(o54Var, o54Var.d1, o54Var.u1.a(), o54Var.u1.f(), (byte) 0);
            o54Var.U0 = h34Var;
            h34Var.a();
        }
        o54Var.U0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        try {
            pb6 pb6Var = new pb6(recyclerView.getContext(), 2);
            pb6Var.a = i;
            v0(pb6Var);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
