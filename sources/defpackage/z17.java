package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class z17 extends q37 {
    public final byte a;
    public final pq b;

    public z17(pq pqVar, byte b) {
        this.a = b;
        this.b = pqVar;
    }

    @Override
    public final void d(v37 v37Var) {
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 0:
                ((c27) pqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((x27) pqVar).e();
                return;
            case 3:
                ((i37) pqVar).n();
                return;
        }
    }

    @Override
    public final void e(v37 v37Var) {
        nk4 b;
        k37 k37Var;
        byte b2 = this.a;
        pq pqVar = this.b;
        switch (b2) {
            case 0:
                ((c27) pqVar).f();
                return;
            case 1:
                ((n27) pqVar).q(true);
                return;
            case 2:
                ((x27) pqVar).e();
                return;
            default:
                i37 i37Var = (i37) pqVar;
                if (v37Var == i37Var.r && v37.a() != null) {
                    u37 u37Var = v37Var.a;
                    x37.b();
                    for (v37 v37Var2 : DesugarCollections.unmodifiableList(u37Var.b)) {
                        if (!DesugarCollections.unmodifiableList(i37Var.r.v).contains(v37Var2) && (b = i37Var.r.b(v37Var2)) != null && (k37Var = (k37) b.a) != null && k37Var.d && !i37Var.w.contains(v37Var2)) {
                            i37Var.o();
                            i37Var.l();
                            return;
                        }
                    }
                }
                i37Var.n();
                return;
        }
    }

    @Override
    public final void f(v37 v37Var) {
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 0:
                ((c27) pqVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((x27) pqVar).e();
                return;
            case 3:
                ((i37) pqVar).n();
                return;
        }
    }

    @Override
    public final void g(v37 v37Var) {
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 0:
                ((c27) pqVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((x27) pqVar).dismiss();
                return;
            case 3:
                i37 i37Var = (i37) pqVar;
                i37Var.r = v37Var;
                i37Var.o();
                i37Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 1:
                ((n27) pqVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((i37) pqVar).n();
                return;
        }
    }

    @Override
    public final void k(v37 v37Var) {
        a37 a37Var;
        boolean z;
        byte b = this.a;
        pq pqVar = this.b;
        switch (b) {
            case 1:
                n27 n27Var = (n27) pqVar;
                SeekBar seekBar = (SeekBar) n27Var.l0.get(v37Var);
                int i = v37Var.p;
                short s = n27.J0;
                if (seekBar != null && n27Var.g0 != v37Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = i37.n0;
                i37 i37Var = (i37) pqVar;
                if (i37Var.Q != v37Var && (a37Var = (a37) i37Var.P.get(v37Var.c)) != null) {
                    int i3 = a37Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a37Var.u(z);
                    a37Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
