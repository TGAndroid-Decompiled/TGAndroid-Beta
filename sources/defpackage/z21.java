package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class z21 implements n9d {
    public Object a = c31.p;
    public ad1 b;
    public final a31 c;

    public z21(a31 a31Var) {
        this.c = a31Var;
    }

    @Override
    public final void a(bga bgaVar, int i) {
        ad1 ad1Var = this.b;
        if (ad1Var != null) {
            ad1Var.a(bgaVar, i);
        }
    }

    public final Object b(w03 w03Var) {
        yl1 yl1Var;
        yl1 yl1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == c31.p || obj == c31.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a31.f;
            a31 a31Var = this.c;
            yl1 yl1Var3 = (yl1) atomicReferenceFieldUpdater.get(a31Var);
            while (true) {
                if (a31Var.s()) {
                    this.a = c31.l;
                    Throwable k = a31Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = z7b.a;
                        throw k;
                    }
                } else {
                    long andIncrement = a31.c.getAndIncrement(a31Var);
                    long j = c31.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (yl1Var3.d != j2) {
                        yl1 h = a31Var.h(j2, yl1Var3);
                        if (h != null) {
                            yl1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        yl1Var = yl1Var3;
                    }
                    Object C = a31Var.C(yl1Var, i2, andIncrement, null);
                    cv3 cv3Var = c31.m;
                    if (C != cv3Var) {
                        cv3 cv3Var2 = c31.o;
                        if (C == cv3Var2) {
                            if (andIncrement < a31Var.o()) {
                                yl1Var.b();
                            }
                            yl1Var3 = yl1Var;
                        } else if (C == c31.n) {
                            ad1 a = dhe.a(wbf.a(w03Var));
                            try {
                                this.b = a;
                                Object C2 = a31Var.C(yl1Var, i2, andIncrement, this);
                                if (C2 == cv3Var) {
                                    a(yl1Var, i2);
                                } else {
                                    if (C2 == cv3Var2) {
                                        if (andIncrement < a31Var.o()) {
                                            yl1Var.b();
                                        }
                                        yl1 yl1Var4 = (yl1) a31.f.get(a31Var);
                                        while (true) {
                                            if (a31Var.s()) {
                                                ad1 ad1Var = this.b;
                                                ad1Var.getClass();
                                                this.b = null;
                                                this.a = c31.l;
                                                Throwable k2 = a31Var.k();
                                                if (k2 == null) {
                                                    ad1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    ad1Var.resumeWith(new cu9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = a31.c.getAndIncrement(a31Var);
                                                long j3 = c31.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (yl1Var4.d != j4) {
                                                    yl1 h2 = a31Var.h(j4, yl1Var4);
                                                    if (h2 != null) {
                                                        yl1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    yl1Var2 = yl1Var4;
                                                }
                                                C2 = a31Var.C(yl1Var2, i3, andIncrement2, this);
                                                bga bgaVar = yl1Var2;
                                                if (C2 == c31.m) {
                                                    a(bgaVar, i3);
                                                    break;
                                                } else if (C2 == c31.o) {
                                                    if (andIncrement2 < a31Var.o()) {
                                                        bgaVar.b();
                                                    }
                                                    yl1Var4 = bgaVar;
                                                } else if (C2 != c31.n) {
                                                    bgaVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        yl1Var.b();
                                    }
                                    this.a = C2;
                                    this.b = null;
                                    a.A(Boolean.TRUE, null);
                                }
                                return a.q();
                            } catch (Throwable th) {
                                a.z();
                                throw th;
                            }
                        } else {
                            yl1Var.b();
                            this.a = C;
                        }
                    } else {
                        wzb.b("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
