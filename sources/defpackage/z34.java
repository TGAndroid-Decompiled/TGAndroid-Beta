package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class z34 extends s54 {
    public final t54 d;

    public z34(t54 t54Var) {
        super(t54Var, 1);
        this.d = t54Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t54 t54Var = this.d;
        m34 m34Var = t54Var.U;
        t54Var.U(m34Var.H0());
        super.b(recyclerView, i, i2);
        u44 u44Var = t54Var.W;
        if (u44Var != null && t54Var.T.getAdapter() == u44Var) {
            u44 u44Var2 = u44Var.y.a;
            if (!u44Var2.J.c0.J && !u44Var2.I) {
                if (m34Var.M0() + 20 > u44Var.b()) {
                    t44 t44Var = u44Var.y;
                    Objects.requireNonNull(t44Var);
                    nm.h3(new wy3(t44Var, (byte) 11));
                }
            }
        }
    }
}
