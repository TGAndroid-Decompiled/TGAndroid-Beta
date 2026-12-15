package defpackage;

import java.util.ArrayList;
public final class yl2 extends ked {
    public final ArrayList l;
    public final i2c m;
    public final az6 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new az6((zy6) oyVar.d);
        this.l = new ArrayList();
        this.m = new i2c();
    }

    @Override
    public final void A(j2c j2cVar) {
        if (this.p != null) {
            return;
        }
        C(j2cVar);
    }

    public final void C(defpackage.j2c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl2.C(j2c):void");
    }

    @Override
    public final boolean a(lz6 lz6Var) {
        bi0 bi0Var = this.k;
        if (bi0Var.a(lz6Var) && bi0Var.i().e.equals(lz6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final d07 c(a67 a67Var, w37 w37Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(a67Var, w37Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(d07 d07Var) {
        ArrayList arrayList = this.l;
        m7f.p(arrayList.remove(d07Var));
        this.k.o(((vl2) d07Var).a);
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
