package defpackage;
public abstract class xc4 extends nj0 {
    public long N;
    public maa O;
    public rf3 P;
    public boolean Q;
    public cx4 R;
    public cx4 S;
    public final gl2 T;
    public final kz U;
    public final te3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public xc4(int i, gl2 gl2Var, kz kzVar) {
        super(i);
        this.T = gl2Var;
        this.U = kzVar;
        this.V = new te3(0, 0);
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
                        rf3 rf3Var = this.P;
                        te3 te3Var = this.V;
                        if (!rf3Var.f(te3Var) || !R(te3Var)) {
                            z3 = false;
                        } else {
                            if (!T(te3Var)) {
                                N(te3Var);
                                this.P.h(te3Var);
                            }
                            z3 = true;
                        }
                    } while (z2 | z3);
                } else if (K()) {
                    do {
                        te3 b = this.O.b();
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
        } catch (qe4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override
    public final int G(cx4 cx4Var) {
        int i;
        if (vt7.h(cx4Var.t) == this.b) {
            i = 4;
        } else {
            i = 0;
        }
        return de9.b(i, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        cx4 cx4Var = this.S;
        if (cx4Var == null) {
            if (this.P != null && x9h.b(this.R.t) == 1) {
                rf3 rf3Var = this.P;
                rf3Var.g(false);
                cx4 cx4Var2 = rf3Var.j;
                if (cx4Var2 != null) {
                    cx4Var = Q(cx4Var2);
                    this.S = cx4Var;
                }
                return false;
            }
            cx4Var = Q(this.R);
            this.S = cx4Var;
        }
        maa d = this.U.d(cx4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(cx4 cx4Var);

    public final boolean R(te3 te3Var) {
        ti4 ti4Var = this.c;
        ti4Var.k();
        int A = A(ti4Var, te3Var, 0);
        if (A != -5) {
            if (A != -4) {
                return false;
            }
            te3Var.c();
            if (!te3Var.isEndOfStream()) {
                this.T.L(this.b, te3Var.e);
                return true;
            }
            return true;
        }
        dld.b("Format changes are not supported.");
        return false;
    }

    public final boolean S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc4.S():boolean");
    }

    public boolean T(te3 te3Var) {
        if (!te3Var.isEndOfStream()) {
            long j = te3Var.e - this.N;
            te3Var.e = j;
            if (this.P != null && j < 0) {
                te3Var.clear();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean U(cx4 cx4Var) {
        return false;
    }

    @Override
    public final a07 h() {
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
    public final void r(boolean z, boolean z2) {
        this.T.L(this.b, 0L);
    }

    @Override
    public final void v() {
        rf3 rf3Var = this.P;
        if (rf3Var != null) {
            rf3Var.i();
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
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        this.N = j;
    }

    public void N(te3 te3Var) {
    }

    public void O(cx4 cx4Var) {
    }

    public cx4 P(cx4 cx4Var) {
        return cx4Var;
    }

    public cx4 Q(cx4 cx4Var) {
        return cx4Var;
    }
}
