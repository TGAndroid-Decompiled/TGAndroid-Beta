package defpackage;

import java.util.ArrayList;
public final class yl2 extends whd {
    public final ArrayList l;
    public final x4c m;
    public final e07 n;
    public wl2 o;
    public xl2 p;
    public long q;
    public long r;

    public yl2(oy oyVar) {
        super((bi0) oyVar.c);
        this.n = new e07((d07) oyVar.d);
        this.l = new ArrayList();
        this.m = new x4c();
    }

    @Override
    public final void A(y4c y4cVar) {
        if (this.p != null) {
            return;
        }
        C(y4cVar);
    }

    public final void C(defpackage.y4c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl2.C(y4c):void");
    }

    @Override
    public final boolean a(p07 p07Var) {
        bi0 bi0Var = this.k;
        if (bi0Var.a(p07Var) && bi0Var.i().e.equals(p07Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        vl2 vl2Var = new vl2(this.k.c(f77Var, ue3Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(h17 h17Var) {
        ArrayList arrayList = this.l;
        vaf.p(arrayList.remove(h17Var));
        this.k.o(((vl2) h17Var).a);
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
