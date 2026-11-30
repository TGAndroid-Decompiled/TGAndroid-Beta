package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class z01 implements hrc {
    public Object a = c11.p;
    public xa1 b;
    public final a11 c;

    public z01(a11 a11Var) {
        this.c = a11Var;
    }

    @Override
    public final void a(s1a s1aVar, int i) {
        xa1 xa1Var = this.b;
        if (xa1Var != null) {
            xa1Var.a(s1aVar, i);
        }
    }

    public final Object b(ln4 ln4Var) {
        sj1 sj1Var;
        sj1 sj1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == c11.p || obj == c11.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a11.f;
            a11 a11Var = this.c;
            sj1 sj1Var3 = (sj1) atomicReferenceFieldUpdater.get(a11Var);
            while (true) {
                if (a11Var.s()) {
                    this.a = c11.l;
                    Throwable k = a11Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = xsa.a;
                        throw k;
                    }
                } else {
                    long andIncrement = a11.c.getAndIncrement(a11Var);
                    long j = c11.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (sj1Var3.d != j2) {
                        sj1 h = a11Var.h(j2, sj1Var3);
                        if (h != null) {
                            sj1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        sj1Var = sj1Var3;
                    }
                    Object C = a11Var.C(sj1Var, i2, andIncrement, null);
                    px5 px5Var = c11.m;
                    if (C != px5Var) {
                        px5 px5Var2 = c11.o;
                        if (C == px5Var2) {
                            if (andIncrement < a11Var.o()) {
                                sj1Var.b();
                            }
                            sj1Var3 = sj1Var;
                        } else if (C == c11.n) {
                            xa1 a = vxd.a(use.a(ln4Var));
                            try {
                                this.b = a;
                                Object C2 = a11Var.C(sj1Var, i2, andIncrement, this);
                                if (C2 == px5Var) {
                                    a(sj1Var, i2);
                                } else {
                                    if (C2 == px5Var2) {
                                        if (andIncrement < a11Var.o()) {
                                            sj1Var.b();
                                        }
                                        sj1 sj1Var4 = (sj1) a11.f.get(a11Var);
                                        while (true) {
                                            if (a11Var.s()) {
                                                xa1 xa1Var = this.b;
                                                xa1Var.getClass();
                                                this.b = null;
                                                this.a = c11.l;
                                                Throwable k2 = a11Var.k();
                                                if (k2 == null) {
                                                    xa1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    xa1Var.resumeWith(new qg9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = a11.c.getAndIncrement(a11Var);
                                                long j3 = c11.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (sj1Var4.d != j4) {
                                                    sj1 h2 = a11Var.h(j4, sj1Var4);
                                                    if (h2 != null) {
                                                        sj1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    sj1Var2 = sj1Var4;
                                                }
                                                C2 = a11Var.C(sj1Var2, i3, andIncrement2, this);
                                                s1a s1aVar = sj1Var2;
                                                if (C2 == c11.m) {
                                                    a(s1aVar, i3);
                                                    break;
                                                } else if (C2 == c11.o) {
                                                    if (andIncrement2 < a11Var.o()) {
                                                        s1aVar.b();
                                                    }
                                                    sj1Var4 = s1aVar;
                                                } else if (C2 != c11.n) {
                                                    s1aVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        sj1Var.b();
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
                            sj1Var.b();
                            this.a = C;
                        }
                    } else {
                        wtb.i("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
