package defpackage;

import java.util.ArrayList;
public abstract class zva extends lh9 {
    public boolean m;
    public boolean n;

    public zva() {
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
    public boolean a(ci9 ci9Var, ua9 ua9Var, ua9 ua9Var2) {
        int i;
        int i2;
        if (ua9Var != null && ((i = ua9Var.b) != (i2 = ua9Var2.b) || ua9Var.c != ua9Var2.c || this.n)) {
            return r(ci9Var, ua9Var, i, ua9Var.c, i2, ua9Var2.c);
        }
        p(ci9Var);
        return true;
    }

    public abstract void p(ci9 ci9Var);

    public abstract boolean q(ci9 ci9Var, ci9 ci9Var2, ua9 ua9Var, int i, int i2, int i3, int i4);

    public abstract boolean r(ci9 ci9Var, ua9 ua9Var, int i, int i2, int i3, int i4);

    public abstract void s(ci9 ci9Var, ua9 ua9Var);

    public boolean t(ci9 ci9Var) {
        if (this.m && !ci9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(ci9 ci9Var) {
        w(ci9Var);
        d(ci9Var);
    }

    public final void v(ci9 ci9Var) {
        x(ci9Var);
        d(ci9Var);
    }

    public abstract void y();

    public void w(ci9 ci9Var) {
    }

    public void x(ci9 ci9Var) {
    }
}
