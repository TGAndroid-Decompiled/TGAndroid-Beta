package defpackage;
public final class xy6 extends dqd {
    public final boolean l;
    public final kbc m;
    public final ibc n;
    public vy6 o;
    public uy6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public xy6(nj0 nj0Var, boolean z) {
        super(nj0Var);
        boolean z2;
        if (z && nj0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new kbc();
        this.n = new ibc();
        lbc h = nj0Var.h();
        if (h != null) {
            this.o = new vy6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new vy6(new wy6(nj0Var.i()), kbc.p, vy6.h);
    }

    @Override
    public final void A(defpackage.lbc r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy6.A(lbc):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final uy6 c(qc7 qc7Var, z63 z63Var, long j) {
        boolean z;
        uy6 uy6Var = new uy6(qc7Var, z63Var, j);
        if (uy6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        nj0 nj0Var = this.k;
        uy6Var.d = nj0Var;
        if (this.r) {
            Object obj = qc7Var.a;
            if (this.o.g != null && obj.equals(vy6.h)) {
                obj = this.o.g;
            }
            uy6Var.a(qc7Var.a(obj));
            return uy6Var;
        }
        this.p = uy6Var;
        if (!this.q) {
            this.q = true;
            y(null, nj0Var);
        }
        return uy6Var;
    }

    public final boolean D(long j) {
        uy6 uy6Var = this.p;
        int b = this.o.b(uy6Var.a.a);
        if (b == -1) {
            return false;
        }
        vy6 vy6Var = this.o;
        ibc ibcVar = this.n;
        vy6Var.f(b, ibcVar, false);
        long j2 = ibcVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        uy6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(d67 d67Var) {
        return this.k.a(d67Var);
    }

    @Override
    public final void o(u67 u67Var) {
        uy6 uy6Var = (uy6) u67Var;
        if (uy6Var.e != null) {
            nj0 nj0Var = uy6Var.d;
            nj0Var.getClass();
            nj0Var.o(uy6Var.e);
        }
        if (u67Var == this.p) {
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
    public final void t(d67 d67Var) {
        bcc bccVar;
        if (this.s) {
            vy6 vy6Var = this.o;
            lbc lbcVar = vy6Var.e;
            if (lbcVar instanceof bcc) {
                bccVar = new bcc(((bcc) lbcVar).e, d67Var);
            } else {
                bccVar = new bcc(lbcVar, d67Var);
            }
            this.o = new vy6(bccVar, vy6Var.f, vy6Var.g);
        } else {
            this.o = new vy6(new wy6(d67Var), kbc.p, vy6.h);
        }
        this.k.t(d67Var);
    }

    @Override
    public final qc7 z(qc7 qc7Var) {
        Object obj = qc7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = vy6.h;
        }
        return qc7Var.a(obj);
    }
}
