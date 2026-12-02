package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class xa5 extends fd9 {
    public final ed5 a;

    public xa5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ed5 ed5Var = this.a;
        ed5Var.b.invalidate();
        ed5Var.P3.invalidate();
    }
}
