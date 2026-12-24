package defpackage;

import java.util.ArrayList;
public abstract class vxa extends li9 {
    public boolean m;
    public boolean n;

    public vxa() {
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
    public boolean a(cj9 cj9Var, mb9 mb9Var, mb9 mb9Var2) {
        int i;
        int i2;
        if (mb9Var != null && ((i = mb9Var.b) != (i2 = mb9Var2.b) || mb9Var.c != mb9Var2.c || this.n)) {
            return r(cj9Var, mb9Var, i, mb9Var.c, i2, mb9Var2.c);
        }
        p(cj9Var);
        return true;
    }

    public abstract void p(cj9 cj9Var);

    public abstract boolean q(cj9 cj9Var, cj9 cj9Var2, mb9 mb9Var, int i, int i2, int i3, int i4);

    public abstract boolean r(cj9 cj9Var, mb9 mb9Var, int i, int i2, int i3, int i4);

    public abstract void s(cj9 cj9Var, mb9 mb9Var);

    public boolean t(cj9 cj9Var) {
        if (this.m && !cj9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(cj9 cj9Var) {
        w(cj9Var);
        d(cj9Var);
    }

    public final void v(cj9 cj9Var) {
        x(cj9Var);
        d(cj9Var);
    }

    public abstract void y();

    public void w(cj9 cj9Var) {
    }

    public void x(cj9 cj9Var) {
    }
}
