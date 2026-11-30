package defpackage;

import java.util.ArrayList;
public final class xj2 extends y7d {
    public final ArrayList l;
    public final wvb m;
    public final av6 n;
    public vj2 o;
    public wj2 p;
    public long q;
    public long r;

    public xj2(qx qxVar) {
        super((rg0) qxVar.c);
        this.n = new av6((zu6) qxVar.d);
        this.l = new ArrayList();
        this.m = new wvb();
    }

    @Override
    public final void A(xvb xvbVar) {
        if (this.p != null) {
            return;
        }
        C(xvbVar);
    }

    public final void C(defpackage.xvb r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj2.C(xvb):void");
    }

    @Override
    public final boolean a(lv6 lv6Var) {
        rg0 rg0Var = this.k;
        if (rg0Var.a(lv6Var) && rg0Var.i().e.equals(lv6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        uj2 uj2Var = new uj2(this.k.c(a27Var, wz6Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(uj2Var);
        return uj2Var;
    }

    @Override
    public final void k() {
        wj2 wj2Var = this.p;
        if (wj2Var == null) {
            super.k();
            return;
        }
        throw wj2Var;
    }

    @Override
    public final void o(ew6 ew6Var) {
        ArrayList arrayList = this.l;
        u0f.p(arrayList.remove(ew6Var));
        this.k.o(((uj2) ew6Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            vj2 vj2Var = this.o;
            vj2Var.getClass();
            C(vj2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
