package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zd8 extends sh9 {
    public final boolean a;
    public final fe8 b;

    public zd8(fe8 fe8Var, int i) {
        this.b = fe8Var;
        this.a = i;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y6b y6bVar;
        fe8 fe8Var = this.b;
        fe8Var.h();
        if (fe8Var.O != null) {
            if (fe8Var.N != null && fe8Var.b()) {
                fe8Var.N.r(false);
                return;
            }
            return;
        }
        ne8 ne8Var = fe8Var.t0;
        if (this.a) {
            y6bVar = ne8Var.c;
        } else {
            y6bVar = ne8Var.b;
        }
        if (y6bVar != null && fe8Var.b()) {
            y6bVar.a();
        }
    }
}
