package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ws2 implements x37, pt3 {
    public final Integer a;
    public xp b;
    public ot3 c;
    public final ys2 d;

    public ws2(ys2 ys2Var, Integer num) {
        this.d = ys2Var;
        this.b = ys2Var.b(null);
        this.c = new ot3(ys2Var.d.c, 0, null);
        this.a = num;
    }

    @Override
    public final void I(int i, t37 t37Var) {
        if (a(i, t37Var)) {
            this.c.e();
        }
    }

    @Override
    public final void N(int i, t37 t37Var, hl2 hl2Var) {
        if (a(i, t37Var)) {
            this.c.a(hl2Var);
        }
    }

    @Override
    public final void O(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var, int i2) {
        if (a(i, t37Var)) {
            xp xpVar = this.b;
            xpVar.h(new nn(xpVar, ke6Var, b(hx6Var, t37Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, t37 t37Var) {
        t37 t37Var2;
        Integer num = this.a;
        ys2 ys2Var = this.d;
        if (t37Var != null) {
            t37Var2 = ys2Var.u(num, t37Var);
            if (t37Var2 == null) {
                return false;
            }
        } else {
            t37Var2 = null;
        }
        int w = ys2Var.w(i, num);
        xp xpVar = this.b;
        if (xpVar.b != w || !Objects.equals((t37) xpVar.c, t37Var2)) {
            this.b = new xp((CopyOnWriteArrayList) ys2Var.c.d, w, t37Var2, (byte) 9);
        }
        ot3 ot3Var = this.c;
        if (ot3Var.a != w || !Objects.equals(ot3Var.b, t37Var2)) {
            this.c = new ot3(ys2Var.d.c, w, t37Var2);
            return true;
        }
        return true;
    }

    public final hx6 b(hx6 hx6Var, t37 t37Var) {
        long j = hx6Var.f;
        ys2 ys2Var = this.d;
        Integer num = this.a;
        long v = ys2Var.v(j, num);
        long j2 = hx6Var.g;
        long v2 = ys2Var.v(j2, num);
        if (v == j && v2 == j2) {
            return hx6Var;
        }
        return new hx6(hx6Var.a, hx6Var.b, hx6Var.c, hx6Var.d, hx6Var.e, v, v2);
    }

    @Override
    public final void h(int i, t37 t37Var, Exception exc) {
        if (a(i, t37Var)) {
            this.c.d(exc);
        }
    }

    @Override
    public final void j(int i, t37 t37Var, hx6 hx6Var) {
        if (a(i, t37Var)) {
            xp xpVar = this.b;
            xpVar.h(new rq6(xpVar, b(hx6Var, t37Var), (byte) 7));
        }
    }

    @Override
    public final void k(int i, t37 t37Var, hx6 hx6Var) {
        if (a(i, t37Var)) {
            xp xpVar = this.b;
            hx6 b = b(hx6Var, t37Var);
            t37 t37Var2 = (t37) xpVar.c;
            t37Var2.getClass();
            xpVar.h(new cw2(xpVar, t37Var2, b, (byte) 18));
        }
    }

    @Override
    public final void n(int i, t37 t37Var, int i2) {
        if (a(i, t37Var)) {
            this.c.c(i2);
        }
    }

    @Override
    public final void s(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var) {
        if (a(i, t37Var)) {
            xp xpVar = this.b;
            xpVar.h(new v37(xpVar, ke6Var, b(hx6Var, t37Var), (byte) 1));
        }
    }

    @Override
    public final void u(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var) {
        if (a(i, t37Var)) {
            xp xpVar = this.b;
            xpVar.h(new v37(xpVar, ke6Var, b(hx6Var, t37Var), (byte) 0));
        }
    }

    @Override
    public final void w(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var, IOException iOException, boolean z) {
        if (a(i, t37Var)) {
            xp xpVar = this.b;
            xpVar.h(new ag(xpVar, ke6Var, b(hx6Var, t37Var), iOException, z));
        }
    }

    @Override
    public final void y(int i, t37 t37Var) {
        if (a(i, t37Var)) {
            this.c.b();
        }
    }
}
