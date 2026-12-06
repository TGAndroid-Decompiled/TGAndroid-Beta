package defpackage;

import android.widget.SeekBar;
import j$.util.DesugarCollections;
public final class zy6 extends s07 {
    public final byte a;
    public final vp b;

    public zy6(vp vpVar, byte b) {
        this.a = b;
        this.b = vpVar;
    }

    @Override
    public final void d(x07 x07Var) {
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 0:
                ((cz6) vpVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((zz6) vpVar).e();
                return;
            case 3:
                ((k07) vpVar).n();
                return;
        }
    }

    @Override
    public final void e(x07 x07Var) {
        ad3 b;
        m07 m07Var;
        byte b2 = this.a;
        vp vpVar = this.b;
        switch (b2) {
            case 0:
                ((cz6) vpVar).f();
                return;
            case 1:
                ((pz6) vpVar).q(true);
                return;
            case 2:
                ((zz6) vpVar).e();
                return;
            default:
                k07 k07Var = (k07) vpVar;
                if (x07Var == k07Var.r && x07.a() != null) {
                    w07 w07Var = x07Var.a;
                    z07.b();
                    for (x07 x07Var2 : DesugarCollections.unmodifiableList(w07Var.b)) {
                        if (!DesugarCollections.unmodifiableList(k07Var.r.v).contains(x07Var2) && (b = k07Var.r.b(x07Var2)) != null && (m07Var = (m07) b.b) != null && m07Var.d && !k07Var.w.contains(x07Var2)) {
                            k07Var.o();
                            k07Var.l();
                            return;
                        }
                    }
                }
                k07Var.n();
                return;
        }
    }

    @Override
    public final void f(x07 x07Var) {
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 0:
                ((cz6) vpVar).f();
                return;
            case 1:
            default:
                return;
            case 2:
                ((zz6) vpVar).e();
                return;
            case 3:
                ((k07) vpVar).n();
                return;
        }
    }

    @Override
    public final void g(x07 x07Var) {
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 0:
                ((cz6) vpVar).dismiss();
                return;
            case 1:
            default:
                return;
            case 2:
                ((zz6) vpVar).dismiss();
                return;
            case 3:
                k07 k07Var = (k07) vpVar;
                k07Var.r = x07Var;
                k07Var.o();
                k07Var.l();
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 1:
                ((pz6) vpVar).q(false);
                return;
            case 2:
            default:
                return;
            case 3:
                ((k07) vpVar).n();
                return;
        }
    }

    @Override
    public final void k(x07 x07Var) {
        c07 c07Var;
        boolean z;
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 1:
                pz6 pz6Var = (pz6) vpVar;
                SeekBar seekBar = (SeekBar) pz6Var.i0.get(x07Var);
                int i = x07Var.p;
                short s = pz6.G0;
                if (seekBar != null && pz6Var.d0 != x07Var) {
                    seekBar.setProgress(i);
                    return;
                }
                return;
            case 2:
            default:
                return;
            case 3:
                int i2 = k07.k0;
                k07 k07Var = (k07) vpVar;
                if (k07Var.N != x07Var && (c07Var = (c07) k07Var.M.get(x07Var.c)) != null) {
                    int i3 = c07Var.v.p;
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c07Var.u(z);
                    c07Var.x.setProgress(i3);
                    return;
                }
                return;
        }
    }
}
