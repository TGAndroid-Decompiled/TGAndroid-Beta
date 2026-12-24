package defpackage;

import android.view.View;
public final class yc7 implements ph9 {
    public final bd7 a;

    public yc7(bd7 bd7Var) {
        this.a = bd7Var;
    }

    @Override
    public final void e(int i, View view) {
        bd7 bd7Var = this.a;
        if (bd7Var.a == 1 && bd7Var.r.f.size() > 1) {
            int i1 = ((fc7) bd7Var.r.f.get(i)).i1();
            boolean z = bd7Var.r.g.get(i1, false);
            boolean z2 = !z;
            if (bd7Var.r.g.size() != 1 || !z) {
                hc7 hc7Var = bd7Var.r;
                if (z) {
                    hc7Var.g.delete(i1);
                } else {
                    hc7Var.g.put(i1, z2);
                }
                if (view instanceof yd2) {
                    ((yd2) view).z3(z2, z2, true);
                }
                bd7Var.l(true);
            }
        }
    }
}
