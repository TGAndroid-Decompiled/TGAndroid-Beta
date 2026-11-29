package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class x14 extends s34 {
    public final t34 d;

    public x14(t34 t34Var) {
        super(t34Var, 1);
        this.d = t34Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t34 t34Var = this.d;
        u14 u14Var = t34Var.R;
        t34Var.U(u14Var.H0());
        super.b(recyclerView, i, i2);
        t24 t24Var = t34Var.T;
        if (t24Var != null && t34Var.Q.getAdapter() == t24Var) {
            t24 t24Var2 = t24Var.y.a;
            if (!t24Var2.G.W.G && !t24Var2.F) {
                if (u14Var.M0() + 20 > t24Var.b()) {
                    s24 s24Var = t24Var.y;
                    Objects.requireNonNull(s24Var);
                    hm.c3(new zw3(s24Var, (byte) 7));
                }
            }
        }
    }
}
