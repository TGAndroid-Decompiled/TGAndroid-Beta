package defpackage;

import java.util.ArrayList;
public abstract class wva extends qg9 {
    public boolean m;
    public boolean n;

    public wva() {
        this.a = null;
        this.b = new ArrayList();
        this.c = (short) 120;
        this.d = (short) 120;
        this.e = (short) 250;
        this.f = (short) 250;
        this.g = (short) 250;
        this.l = (short) 0;
        this.m = true;
    }

    @Override
    public boolean a(hh9 hh9Var, r99 r99Var, r99 r99Var2) {
        int i;
        int i2;
        if (r99Var != null && ((i = r99Var.b) != (i2 = r99Var2.b) || r99Var.c != r99Var2.c || this.n)) {
            return r(hh9Var, r99Var, i, r99Var.c, i2, r99Var2.c);
        }
        p(hh9Var);
        return true;
    }

    public abstract void p(hh9 hh9Var);

    public abstract boolean q(hh9 hh9Var, hh9 hh9Var2, r99 r99Var, int i, int i2, int i3, int i4);

    public abstract boolean r(hh9 hh9Var, r99 r99Var, int i, int i2, int i3, int i4);

    public abstract void s(hh9 hh9Var, r99 r99Var);

    public boolean t(hh9 hh9Var) {
        if (this.m && !hh9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(hh9 hh9Var) {
        w(hh9Var);
        d(hh9Var);
    }

    public final void v(hh9 hh9Var) {
        x(hh9Var);
        d(hh9Var);
    }

    public abstract void y();

    public void w(hh9 hh9Var) {
    }

    public void x(hh9 hh9Var) {
    }
}
