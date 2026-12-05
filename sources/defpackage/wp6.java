package defpackage;
public final class wp6 extends pbd {
    public final boolean l;
    public final mzb m;
    public final kzb n;
    public up6 o;
    public tp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public wp6(qh0 qh0Var, boolean z) {
        super(qh0Var);
        boolean z2;
        if (z && qh0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new mzb();
        this.n = new kzb();
        nzb h = qh0Var.h();
        if (h != null) {
            this.o = new up6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new up6(new vp6(qh0Var.i()), mzb.p, up6.h);
    }

    @Override
    public final void A(defpackage.nzb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp6.A(nzb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final tp6 c(d47 d47Var, z17 z17Var, long j) {
        boolean z;
        tp6 tp6Var = new tp6(d47Var, z17Var, j);
        if (tp6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        q4f.p(z);
        qh0 qh0Var = this.k;
        tp6Var.d = qh0Var;
        if (this.r) {
            Object obj = d47Var.a;
            if (this.o.g != null && obj.equals(up6.h)) {
                obj = this.o.g;
            }
            tp6Var.b(d47Var.a(obj));
            return tp6Var;
        }
        this.p = tp6Var;
        if (!this.q) {
            this.q = true;
            y(null, qh0Var);
        }
        return tp6Var;
    }

    public final boolean D(long j) {
        tp6 tp6Var = this.p;
        int b = this.o.b(tp6Var.a.a);
        if (b == -1) {
            return false;
        }
        up6 up6Var = this.o;
        kzb kzbVar = this.n;
        up6Var.f(b, kzbVar, false);
        long j2 = kzbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        tp6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(nx6 nx6Var) {
        return this.k.a(nx6Var);
    }

    @Override
    public final void o(gy6 gy6Var) {
        tp6 tp6Var = (tp6) gy6Var;
        if (tp6Var.e != null) {
            qh0 qh0Var = tp6Var.d;
            qh0Var.getClass();
            qh0Var.o(tp6Var.e);
        }
        if (gy6Var == this.p) {
            this.p = null;
        }
    }

    @Override
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override
    public final void t(nx6 nx6Var) {
        yzb yzbVar;
        if (this.s) {
            up6 up6Var = this.o;
            nzb nzbVar = up6Var.e;
            if (nzbVar instanceof yzb) {
                yzbVar = new yzb(((yzb) nzbVar).e, nx6Var);
            } else {
                yzbVar = new yzb(nzbVar, nx6Var);
            }
            this.o = new up6(yzbVar, up6Var.f, up6Var.g);
        } else {
            this.o = new up6(new vp6(nx6Var), mzb.p, up6.h);
        }
        this.k.t(nx6Var);
    }

    @Override
    public final d47 z(d47 d47Var) {
        Object obj = d47Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = up6.h;
        }
        return d47Var.a(obj);
    }
}
