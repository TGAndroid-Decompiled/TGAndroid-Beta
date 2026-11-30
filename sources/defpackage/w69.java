package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class w69 extends kb9 {
    public final e76 a;
    public final c79 b;

    public w69(c79 c79Var, e76 e76Var) {
        this.b = c79Var;
        this.a = e76Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        c79 c79Var = this.b;
        if (c79Var.x && c79Var.y && !c79Var.w) {
            int M0 = this.a.M0();
            loadCount = c79Var.getLoadCount();
            if (M0 >= (c79Var.f.b() - 1) - loadCount) {
                c79Var.c();
            }
        }
    }
}
