package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ze7 {
    public final e a;
    public final df7 b;

    public ze7(df7 df7Var, e eVar) {
        this.b = df7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        df7 df7Var = this.b;
        ue7 ue7Var = df7Var.f;
        boolean z2 = false;
        if (df7Var.getNeededLayoutManager() != df7Var.getCurrentLayoutManager() && df7Var.a()) {
            if (ue7Var.Q0 > 0) {
                df7Var.S = true;
                df7Var.o(false);
                return;
            }
            df7Var.b.setLayoutManager(df7Var.getNeededLayoutManager());
        }
        if (z && !df7Var.a()) {
            z = false;
        }
        if (!z || ue7Var.K() > 0) {
            z2 = z;
        }
        df7Var.o(z2);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        long j;
        df7 df7Var = this.b;
        c57 c57Var = df7Var.O;
        if (df7Var.b.getLayoutManager() != df7Var.d && df7Var.N) {
            an.r(c57Var);
            if (this.a.getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            an.i3(c57Var, j);
        }
    }
}
