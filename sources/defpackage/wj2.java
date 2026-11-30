package defpackage;

import java.util.ArrayList;
public final class wj2 extends f6d {
    public final ArrayList l;
    public final pub m;
    public final yt6 n;
    public uj2 o;
    public vj2 p;
    public long q;
    public long r;

    public wj2(qx qxVar) {
        super((rg0) qxVar.c);
        this.n = new yt6((xt6) qxVar.d);
        this.l = new ArrayList();
        this.m = new pub();
    }

    @Override
    public final void A(qub qubVar) {
        if (this.p != null) {
            return;
        }
        C(qubVar);
    }

    public final void C(defpackage.qub r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj2.C(qub):void");
    }

    @Override
    public final boolean a(ju6 ju6Var) {
        rg0 rg0Var = this.k;
        if (rg0Var.a(ju6Var) && rg0Var.i().e.equals(ju6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        tj2 tj2Var = new tj2(this.k.c(z07Var, vy6Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(tj2Var);
        return tj2Var;
    }

    @Override
    public final void k() {
        vj2 vj2Var = this.p;
        if (vj2Var == null) {
            super.k();
            return;
        }
        throw vj2Var;
    }

    @Override
    public final void o(bv6 bv6Var) {
        ArrayList arrayList = this.l;
        yye.p(arrayList.remove(bv6Var));
        this.k.o(((tj2) bv6Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            uj2 uj2Var = this.o;
            uj2Var.getClass();
            C(uj2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
