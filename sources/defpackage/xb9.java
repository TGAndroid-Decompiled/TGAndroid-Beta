package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class xb9 extends ag9 {
    public final tb6 a;
    public final dc9 b;

    public xb9(dc9 dc9Var, tb6 tb6Var) {
        this.b = dc9Var;
        this.a = tb6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        dc9 dc9Var = this.b;
        if (dc9Var.x && dc9Var.y && !dc9Var.w) {
            int M0 = this.a.M0();
            loadCount = dc9Var.getLoadCount();
            if (M0 >= (dc9Var.f.b() - 1) - loadCount) {
                dc9Var.c();
            }
        }
    }
}
