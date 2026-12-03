package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ya5 extends fd9 {
    public final fd5 a;

    public ya5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fd5 fd5Var = this.a;
        fd5Var.b.invalidate();
        fd5Var.P3.invalidate();
    }
}
