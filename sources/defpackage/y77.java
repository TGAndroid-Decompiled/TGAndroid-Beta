package defpackage;

import org.telegram.ui.ActionBar.e;
public final class y77 {
    public final e a;
    public final d87 b;

    public y77(d87 d87Var, e eVar) {
        this.b = d87Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        d87 d87Var = this.b;
        t77 t77Var = d87Var.f;
        boolean z2 = false;
        if (d87Var.getNeededLayoutManager() != d87Var.getCurrentLayoutManager() && d87Var.a()) {
            if (t77Var.N0 > 0) {
                d87Var.P = true;
                d87Var.o(false);
                return;
            }
            d87Var.b.setLayoutManager(d87Var.getNeededLayoutManager());
        }
        if (z && !d87Var.a()) {
            z = false;
        }
        if (!z || t77Var.K() > 0) {
            z2 = z;
        }
        d87Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        d87 d87Var = this.b;
        d86 d86Var = d87Var.L;
        if (d87Var.b.getLayoutManager() != d87Var.d && d87Var.K) {
            bm.r(d86Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            bm.g3(d86Var, j);
        }
    }
}
