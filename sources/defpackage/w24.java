package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class w24 extends r44 {
    public final s44 d;

    public w24(s44 s44Var) {
        super(s44Var, 1);
        this.d = s44Var;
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
        s44 s44Var = this.d;
        t24 t24Var = s44Var.R;
        s44Var.V(t24Var.H0());
        super.b(recyclerView, i, i2);
        s34 s34Var = s44Var.T;
        if (s34Var != null && s44Var.Q.getAdapter() == s34Var) {
            s34 s34Var2 = s34Var.y.a;
            if (!s34Var2.G.W.G && !s34Var2.F) {
                if (t24Var.M0() + 20 > s34Var.b()) {
                    r34 r34Var = s34Var.y;
                    Objects.requireNonNull(r34Var);
                    pl.e3(new yx3(r34Var, (byte) 7));
                }
            }
        }
    }
}
