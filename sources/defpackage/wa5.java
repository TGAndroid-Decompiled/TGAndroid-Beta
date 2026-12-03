package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class wa5 extends ed9 {
    public final dd5 a;

    public wa5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dd5 dd5Var = this.a;
        dd5Var.b.invalidate();
        dd5Var.P3.invalidate();
    }
}
