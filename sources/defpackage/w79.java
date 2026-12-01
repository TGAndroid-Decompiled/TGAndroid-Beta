package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class w79 extends lc9 {
    public final a86 a;
    public final c89 b;

    public w79(c89 c89Var, a86 a86Var) {
        this.b = c89Var;
        this.a = a86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        c89 c89Var = this.b;
        if (c89Var.x && c89Var.y && !c89Var.w) {
            int M0 = this.a.M0();
            loadCount = c89Var.getLoadCount();
            if (M0 >= (c89Var.f.b() - 1) - loadCount) {
                c89Var.c();
            }
        }
    }
}
