package defpackage;
public abstract class yb4 extends qi0 {
    public long N;
    public g9a O;
    public we3 P;
    public boolean Q;
    public ew4 R;
    public ew4 S;
    public final mk2 T;
    public final my U;
    public final xd3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public yb4(int i, mk2 mk2Var, my myVar) {
        super(i);
        this.T = mk2Var;
        this.U = myVar;
        this.V = new xd3(0, 0);
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        try {
            if (this.W && !this.Q && S()) {
                if (this.P != null) {
                    do {
                        if (K()) {
                            z2 = L();
                        } else {
                            z2 = false;
                        }
                        we3 we3Var = this.P;
                        xd3 xd3Var = this.V;
                        if (!we3Var.f(xd3Var) || !R(xd3Var)) {
                            z3 = false;
                        } else {
                            if (!T(xd3Var)) {
                                N(xd3Var);
                                this.P.h(xd3Var);
                            }
                            z3 = true;
                        }
                    } while (z2 | z3);
                } else if (K()) {
                    do {
                        xd3 b = this.O.b();
                        if (b != null) {
                            if (!this.Y) {
                                if (R(b)) {
                                    if (T(b)) {
                                        z = true;
                                        continue;
                                    } else {
                                        this.Y = true;
                                    }
                                }
                            }
                            boolean isEndOfStream = b.isEndOfStream();
                            if (this.O.g()) {
                                this.Y = false;
                                this.Q = isEndOfStream;
                                z = !isEndOfStream;
                                continue;
                            }
                        }
                        z = false;
                        continue;
                    } while (z);
                }
            }
        } catch (td4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override
    public final int G(ew4 ew4Var) {
        int i;
        if (ns7.h(ew4Var.t) == this.b) {
            i = 4;
        } else {
            i = 0;
        }
        return le9.c(i, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        ew4 ew4Var = this.S;
        if (ew4Var == null) {
            if (this.P != null && xnf.b(this.R.t) == 1) {
                we3 we3Var = this.P;
                we3Var.g(false);
                ew4 ew4Var2 = we3Var.j;
                if (ew4Var2 != null) {
                    ew4Var = Q(ew4Var2);
                    this.S = ew4Var;
                }
                return false;
            }
            ew4Var = Q(this.R);
            this.S = ew4Var;
        }
        g9a d = this.U.d(ew4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(ew4 ew4Var);

    public final boolean R(xd3 xd3Var) {
        bb4 bb4Var = this.c;
        bb4Var.b();
        int A = A(bb4Var, xd3Var, 0);
        if (A != -5) {
            if (A != -4) {
                return false;
            }
            xd3Var.e();
            if (!xd3Var.isEndOfStream()) {
                this.T.K(this.b, xd3Var.e);
                return true;
            }
            return true;
        }
        wzb.b("Format changes are not supported.");
        return false;
    }

    public final boolean S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb4.S():boolean");
    }

    public boolean T(xd3 xd3Var) {
        if (!xd3Var.isEndOfStream()) {
            long j = xd3Var.e - this.N;
            xd3Var.e = j;
            if (this.P != null && j < 0) {
                xd3Var.clear();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean U(ew4 ew4Var) {
        return false;
    }

    @Override
    public final xy6 h() {
        return this.T;
    }

    @Override
    public final boolean l() {
        return this.Q;
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void q(boolean z, boolean z2) {
        this.T.K(this.b, 0L);
    }

    @Override
    public final void v() {
        we3 we3Var = this.P;
        if (we3Var != null) {
            we3Var.i();
        }
    }

    @Override
    public final void w() {
        this.W = true;
    }

    @Override
    public final void x() {
        this.W = false;
    }

    @Override
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        this.N = j;
    }

    public void N(xd3 xd3Var) {
    }

    public void O(ew4 ew4Var) {
    }

    public ew4 P(ew4 ew4Var) {
        return ew4Var;
    }

    public ew4 Q(ew4 ew4Var) {
        return ew4Var;
    }
}
