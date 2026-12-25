package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class x31 implements pad {
    public Object a = a41.p;
    public xd1 b;
    public final y31 c;

    public x31(y31 y31Var) {
        this.c = y31Var;
    }

    @Override
    public final void a(rga rgaVar, int i) {
        xd1 xd1Var = this.b;
        if (xd1Var != null) {
            xd1Var.a(rgaVar, i);
        }
    }

    public final Object b(w13 w13Var) {
        um1 um1Var;
        um1 um1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == a41.p || obj == a41.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = y31.f;
            y31 y31Var = this.c;
            um1 um1Var3 = (um1) atomicReferenceFieldUpdater.get(y31Var);
            while (true) {
                if (y31Var.s()) {
                    this.a = a41.l;
                    Throwable k = y31Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = x8b.a;
                        throw k;
                    }
                } else {
                    long andIncrement = y31.c.getAndIncrement(y31Var);
                    long j = a41.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (um1Var3.d != j2) {
                        um1 h = y31Var.h(j2, um1Var3);
                        if (h != null) {
                            um1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        um1Var = um1Var3;
                    }
                    Object C = y31Var.C(um1Var, i2, andIncrement, null);
                    a36 a36Var = a41.m;
                    if (C != a36Var) {
                        a36 a36Var2 = a41.o;
                        if (C == a36Var2) {
                            if (andIncrement < y31Var.o()) {
                                um1Var.b();
                            }
                            um1Var3 = um1Var;
                        } else if (C == a41.n) {
                            xd1 a = lie.a(fdf.a(w13Var));
                            try {
                                this.b = a;
                                Object C2 = y31Var.C(um1Var, i2, andIncrement, this);
                                if (C2 == a36Var) {
                                    a(um1Var, i2);
                                } else {
                                    if (C2 == a36Var2) {
                                        if (andIncrement < y31Var.o()) {
                                            um1Var.b();
                                        }
                                        um1 um1Var4 = (um1) y31.f.get(y31Var);
                                        while (true) {
                                            if (y31Var.s()) {
                                                xd1 xd1Var = this.b;
                                                xd1Var.getClass();
                                                this.b = null;
                                                this.a = a41.l;
                                                Throwable k2 = y31Var.k();
                                                if (k2 == null) {
                                                    xd1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    xd1Var.resumeWith(new tu9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = y31.c.getAndIncrement(y31Var);
                                                long j3 = a41.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (um1Var4.d != j4) {
                                                    um1 h2 = y31Var.h(j4, um1Var4);
                                                    if (h2 != null) {
                                                        um1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    um1Var2 = um1Var4;
                                                }
                                                C2 = y31Var.C(um1Var2, i3, andIncrement2, this);
                                                rga rgaVar = um1Var2;
                                                if (C2 == a41.m) {
                                                    a(rgaVar, i3);
                                                    break;
                                                } else if (C2 == a41.o) {
                                                    if (andIncrement2 < y31Var.o()) {
                                                        rgaVar.b();
                                                    }
                                                    um1Var4 = rgaVar;
                                                } else if (C2 != a41.n) {
                                                    rgaVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        um1Var.b();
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
                            um1Var.b();
                            this.a = C;
                        }
                    } else {
                        qac.g("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
