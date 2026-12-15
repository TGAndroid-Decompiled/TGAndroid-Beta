package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class xy5 extends rg9 {
    public final lb6 a;
    public final jz5 b;

    public xy5(jz5 jz5Var, lb6 lb6Var) {
        this.b = jz5Var;
        this.a = lb6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jz5 jz5Var = this.b;
        jz5Var.D0();
        if (jz5Var.H1 && !jz5Var.G1) {
            if (jz5Var.I1 - this.a.M0() < 10) {
                jz5Var.z0();
            }
        }
    }
}
