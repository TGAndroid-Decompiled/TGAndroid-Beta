package defpackage;

import java.util.ArrayList;
public final class yl2 extends zdd {
    public final ArrayList l;
    public final z1c m;
    public final wy6 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new wy6((vy6) oyVar.d);
        this.l = new ArrayList();
        this.m = new z1c();
    }

    @Override
    public final void A(a2c a2cVar) {
        if (this.p != null) {
            return;
        }
        C(a2cVar);
    }

    public final void C(defpackage.a2c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl2.C(a2c):void");
    }

    @Override
    public final boolean a(hz6 hz6Var) {
        bi0 bi0Var = this.k;
        if (bi0Var.a(hz6Var) && bi0Var.i().e.equals(hz6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(w57Var, s37Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(zz6 zz6Var) {
        ArrayList arrayList = this.l;
        a7f.p(arrayList.remove(zz6Var));
        this.k.o(((vl2) zz6Var).a);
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
