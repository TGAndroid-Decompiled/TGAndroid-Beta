package defpackage;

import android.view.View;
import android.view.WindowInsets;
public final class xy2 implements ur4, qu7 {
    public final cz2 a;

    public xy2(cz2 cz2Var) {
        this.a = cz2Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        boolean z;
        WindowInsets g = a7dVar.g();
        cz2 cz2Var = this.a;
        cz2Var.r0(g);
        fm0 fm0Var = cz2Var.T1;
        if (a7dVar.a.f(8).d > 0) {
            z = true;
        } else {
            z = false;
        }
        fm0Var.a(z, true);
        return a7d.b;
    }

    @Override
    public final void a(int i) {
        int min = Math.min(i, hl.M(144.0f));
        if (i > 0) {
            min -= hl.M(8.0f);
        }
        cz2 cz2Var = this.a;
        if (cz2Var.g2 != min) {
            cz2Var.g2 = min;
            cz2Var.S1.a(min);
            cz2Var.c2.postOnAnimation(new fe2(cz2Var, (byte) 18));
        }
    }
}
