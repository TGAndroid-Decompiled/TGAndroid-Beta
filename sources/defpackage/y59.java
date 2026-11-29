package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class y59 extends na9 {
    public final v66 a;
    public final e69 b;

    public y59(e69 e69Var, v66 v66Var) {
        this.b = e69Var;
        this.a = v66Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        e69 e69Var = this.b;
        if (e69Var.x && e69Var.y && !e69Var.w) {
            int M0 = this.a.M0();
            loadCount = e69Var.getLoadCount();
            if (M0 >= (e69Var.f.b() - 1) - loadCount) {
                e69Var.c();
            }
        }
    }
}
