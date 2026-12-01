package defpackage;

import java.util.ArrayList;
public abstract class yqa extends dc9 {
    public boolean m;
    public boolean n;

    public yqa() {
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
    public boolean a(vc9 vc9Var, z49 z49Var, z49 z49Var2) {
        int i;
        int i2;
        if (z49Var != null && ((i = z49Var.b) != (i2 = z49Var2.b) || z49Var.c != z49Var2.c || this.n)) {
            return r(vc9Var, z49Var, i, z49Var.c, i2, z49Var2.c);
        }
        p(vc9Var);
        return true;
    }

    public abstract void p(vc9 vc9Var);

    public abstract boolean q(vc9 vc9Var, vc9 vc9Var2, z49 z49Var, int i, int i2, int i3, int i4);

    public abstract boolean r(vc9 vc9Var, z49 z49Var, int i, int i2, int i3, int i4);

    public abstract void s(vc9 vc9Var, z49 z49Var);

    public boolean t(vc9 vc9Var) {
        if (this.m && !vc9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(vc9 vc9Var) {
        w(vc9Var);
        d(vc9Var);
    }

    public final void v(vc9 vc9Var) {
        x(vc9Var);
        d(vc9Var);
    }

    public abstract void y();

    public void w(vc9 vc9Var) {
    }

    public void x(vc9 vc9Var) {
    }
}
