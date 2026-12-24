package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class z31 implements zbd {
    public Object a = c41.p;
    public zd1 b;
    public final a41 c;

    public z31(a41 a41Var) {
        this.c = a41Var;
    }

    @Override
    public final void a(rha rhaVar, int i) {
        zd1 zd1Var = this.b;
        if (zd1Var != null) {
            zd1Var.a(rhaVar, i);
        }
    }

    public final Object b(y13 y13Var) {
        wm1 wm1Var;
        wm1 wm1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == c41.p || obj == c41.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a41.f;
            a41 a41Var = this.c;
            wm1 wm1Var3 = (wm1) atomicReferenceFieldUpdater.get(a41Var);
            while (true) {
                if (a41Var.s()) {
                    this.a = c41.l;
                    Throwable k = a41Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = w9b.a;
                        throw k;
                    }
                } else {
                    long andIncrement = a41.c.getAndIncrement(a41Var);
                    long j = c41.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (wm1Var3.d != j2) {
                        wm1 h = a41Var.h(j2, wm1Var3);
                        if (h != null) {
                            wm1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        wm1Var = wm1Var3;
                    }
                    Object C = a41Var.C(wm1Var, i2, andIncrement, null);
                    e36 e36Var = c41.m;
                    if (C != e36Var) {
                        e36 e36Var2 = c41.o;
                        if (C == e36Var2) {
                            if (andIncrement < a41Var.o()) {
                                wm1Var.b();
                            }
                            wm1Var3 = wm1Var;
                        } else if (C == c41.n) {
                            zd1 a = tje.a(jef.a(y13Var));
                            try {
                                this.b = a;
                                Object C2 = a41Var.C(wm1Var, i2, andIncrement, this);
                                if (C2 == e36Var) {
                                    a(wm1Var, i2);
                                } else {
                                    if (C2 == e36Var2) {
                                        if (andIncrement < a41Var.o()) {
                                            wm1Var.b();
                                        }
                                        wm1 wm1Var4 = (wm1) a41.f.get(a41Var);
                                        while (true) {
                                            if (a41Var.s()) {
                                                zd1 zd1Var = this.b;
                                                zd1Var.getClass();
                                                this.b = null;
                                                this.a = c41.l;
                                                Throwable k2 = a41Var.k();
                                                if (k2 == null) {
                                                    zd1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    zd1Var.resumeWith(new tv9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = a41.c.getAndIncrement(a41Var);
                                                long j3 = c41.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (wm1Var4.d != j4) {
                                                    wm1 h2 = a41Var.h(j4, wm1Var4);
                                                    if (h2 != null) {
                                                        wm1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    wm1Var2 = wm1Var4;
                                                }
                                                C2 = a41Var.C(wm1Var2, i3, andIncrement2, this);
                                                rha rhaVar = wm1Var2;
                                                if (C2 == c41.m) {
                                                    a(rhaVar, i3);
                                                    break;
                                                } else if (C2 == c41.o) {
                                                    if (andIncrement2 < a41Var.o()) {
                                                        rhaVar.b();
                                                    }
                                                    wm1Var4 = rhaVar;
                                                } else if (C2 != c41.n) {
                                                    rhaVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        wm1Var.b();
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
                            wm1Var.b();
                            this.a = C;
                        }
                    } else {
                        w5c.h("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
