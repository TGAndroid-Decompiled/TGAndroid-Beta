package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class yw5 extends ue9 {
    public final l96 a;
    public final lx5 b;

    public yw5(lx5 lx5Var, l96 l96Var) {
        this.b = lx5Var;
        this.a = l96Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lx5 lx5Var = this.b;
        lx5Var.D0();
        if (lx5Var.H1 && !lx5Var.G1) {
            if (lx5Var.I1 - this.a.M0() < 10) {
                lx5Var.z0();
            }
        }
    }
}
