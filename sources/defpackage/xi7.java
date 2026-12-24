package defpackage;

import android.view.View;
public final class xi7 implements io9 {
    public final aj7 a;

    public xi7(aj7 aj7Var) {
        this.a = aj7Var;
    }

    @Override
    public final void d(int i, View view) {
        aj7 aj7Var = this.a;
        if (aj7Var.a == 1 && aj7Var.r.f.size() > 1) {
            int i1 = ((fi7) aj7Var.r.f.get(i)).i1();
            boolean z = aj7Var.r.g.get(i1, false);
            boolean z2 = !z;
            if (aj7Var.r.g.size() != 1 || !z) {
                hi7 hi7Var = aj7Var.r;
                if (z) {
                    hi7Var.g.delete(i1);
                } else {
                    hi7Var.g.put(i1, z2);
                }
                if (view instanceof eg2) {
                    ((eg2) view).A3(z2, z2, true);
                }
                aj7Var.l(true);
            }
        }
    }
}
