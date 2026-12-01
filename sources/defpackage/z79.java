package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class z79 extends oc9 {
    public final b86 a;
    public final f89 b;

    public z79(f89 f89Var, b86 b86Var) {
        this.b = f89Var;
        this.a = b86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        f89 f89Var = this.b;
        if (f89Var.x && f89Var.y && !f89Var.w) {
            int M0 = this.a.M0();
            loadCount = f89Var.getLoadCount();
            if (M0 >= (f89Var.f.b() - 1) - loadCount) {
                f89Var.c();
            }
        }
    }
}
