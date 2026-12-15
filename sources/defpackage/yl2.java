package defpackage;

import java.util.ArrayList;
public final class yl2 extends ied {
    public final ArrayList l;
    public final g2c m;
    public final zy6 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new zy6((yy6) oyVar.d);
        this.l = new ArrayList();
        this.m = new g2c();
    }

    @Override
    public final void A(h2c h2cVar) {
        if (this.p != null) {
            return;
        }
        C(h2cVar);
    }

    public final void C(defpackage.h2c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl2.C(h2c):void");
    }

    @Override
    public final boolean a(kz6 kz6Var) {
        bi0 bi0Var = this.k;
        if (bi0Var.a(kz6Var) && bi0Var.i().e.equals(kz6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(z57Var, v37Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(vl2Var);
        return vl2Var;
    }

    @Override
    public final void k() {
        xl2 xl2Var = this.p;
        if (xl2Var == null) {
            super.k();
            return;
        }
        throw xl2Var;
    }

    @Override
    public final void o(c07 c07Var) {
        ArrayList arrayList = this.l;
        k7f.p(arrayList.remove(c07Var));
        this.k.o(((vl2) c07Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            wl2 wl2Var = this.o;
            wl2Var.getClass();
            C(wl2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
