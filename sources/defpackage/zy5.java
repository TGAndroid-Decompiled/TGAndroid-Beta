package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zy5 extends ug9 {
    public final nb6 a;
    public final lz5 b;

    public zy5(lz5 lz5Var, nb6 nb6Var) {
        this.b = lz5Var;
        this.a = nb6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lz5 lz5Var = this.b;
        lz5Var.D0();
        if (lz5Var.H1 && !lz5Var.G1) {
            if (lz5Var.I1 - this.a.M0() < 10) {
                lz5Var.z0();
            }
        }
    }
}
