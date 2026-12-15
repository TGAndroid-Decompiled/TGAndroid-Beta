package defpackage;

import android.view.View;
public final class wb7 implements uf9 {
    public final zb7 a;

    public wb7(zb7 zb7Var) {
        this.a = zb7Var;
    }

    @Override
    public final void c(int i, View view) {
        zb7 zb7Var = this.a;
        if (zb7Var.a == 1 && zb7Var.r.f.size() > 1) {
            int f1 = ((db7) zb7Var.r.f.get(i)).f1();
            boolean z = zb7Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (zb7Var.r.g.size() != 1 || !z) {
                fb7 fb7Var = zb7Var.r;
                if (z) {
                    fb7Var.g.delete(f1);
                } else {
                    fb7Var.g.put(f1, z2);
                }
                if (view instanceof yd2) {
                    ((yd2) view).q3(z2, z2, true);
                }
                zb7Var.l(true);
            }
        }
    }
}
