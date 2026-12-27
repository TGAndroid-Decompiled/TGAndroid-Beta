package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class xk9 extends fp9 {
    public final xh6 a;
    public final dl9 b;

    public xk9(dl9 dl9Var, xh6 xh6Var) {
        this.b = dl9Var;
        this.a = xh6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        dl9 dl9Var = this.b;
        if (dl9Var.x && dl9Var.y && !dl9Var.w) {
            int M0 = this.a.M0();
            loadCount = dl9Var.getLoadCount();
            if (M0 >= (dl9Var.f.b() - 1) - loadCount) {
                dl9Var.c();
            }
        }
    }
}
