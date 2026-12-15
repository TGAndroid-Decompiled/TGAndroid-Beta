package defpackage;

import java.util.ArrayList;
public final class yl2 extends med {
    public final ArrayList l;
    public final k2c m;
    public final cz6 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new cz6((bz6) oyVar.d);
        this.l = new ArrayList();
        this.m = new k2c();
    }

    @Override
    public final void A(l2c l2cVar) {
        if (this.p != null) {
            return;
        }
        C(l2cVar);
    }

    public final void C(defpackage.l2c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl2.C(l2c):void");
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        bi0 bi0Var = this.k;
        if (bi0Var.a(nz6Var) && bi0Var.i().e.equals(nz6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(c67Var, y37Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(f07 f07Var) {
        ArrayList arrayList = this.l;
        o7f.p(arrayList.remove(f07Var));
        this.k.o(((vl2) f07Var).a);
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
