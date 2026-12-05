package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class x11 implements gwc {
    public Object a = a21.p;
    public wb1 b;
    public final y11 c;

    public x11(y11 y11Var) {
        this.c = y11Var;
    }

    @Override
    public final void a(a6a a6aVar, int i) {
        wb1 wb1Var = this.b;
        if (wb1Var != null) {
            wb1Var.a(a6aVar, i);
        }
    }

    public final Object b(qp4 qp4Var) {
        rk1 rk1Var;
        rk1 rk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == a21.p || obj == a21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = y11.f;
            y11 y11Var = this.c;
            rk1 rk1Var3 = (rk1) atomicReferenceFieldUpdater.get(y11Var);
            while (true) {
                if (y11Var.s()) {
                    this.a = a21.l;
                    Throwable k = y11Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = qxa.a;
                        throw k;
                    }
                } else {
                    long andIncrement = y11.c.getAndIncrement(y11Var);
                    long j = a21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (rk1Var3.d != j2) {
                        rk1 h = y11Var.h(j2, rk1Var3);
                        if (h != null) {
                            rk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        rk1Var = rk1Var3;
                    }
                    Object C = y11Var.C(rk1Var, i2, andIncrement, null);
                    ct8 ct8Var = a21.m;
                    if (C != ct8Var) {
                        ct8 ct8Var2 = a21.o;
                        if (C == ct8Var2) {
                            if (andIncrement < y11Var.o()) {
                                rk1Var.b();
                            }
                            rk1Var3 = rk1Var;
                        } else if (C == a21.n) {
                            wb1 a = q3e.a(hye.a(qp4Var));
                            try {
                                this.b = a;
                                Object C2 = y11Var.C(rk1Var, i2, andIncrement, this);
                                if (C2 == ct8Var) {
                                    a(rk1Var, i2);
                                } else {
                                    if (C2 == ct8Var2) {
                                        if (andIncrement < y11Var.o()) {
                                            rk1Var.b();
                                        }
                                        rk1 rk1Var4 = (rk1) y11.f.get(y11Var);
                                        while (true) {
                                            if (y11Var.s()) {
                                                wb1 wb1Var = this.b;
                                                wb1Var.getClass();
                                                this.b = null;
                                                this.a = a21.l;
                                                Throwable k2 = y11Var.k();
                                                if (k2 == null) {
                                                    wb1Var.resumeWith(Boolean.FALSE);
                                                } else {
                                                    wb1Var.resumeWith(new xk9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = y11.c.getAndIncrement(y11Var);
                                                long j3 = a21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (rk1Var4.d != j4) {
                                                    rk1 h2 = y11Var.h(j4, rk1Var4);
                                                    if (h2 != null) {
                                                        rk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    rk1Var2 = rk1Var4;
                                                }
                                                C2 = y11Var.C(rk1Var2, i3, andIncrement2, this);
                                                a6a a6aVar = rk1Var2;
                                                if (C2 == a21.m) {
                                                    a(a6aVar, i3);
                                                    break;
                                                } else if (C2 == a21.o) {
                                                    if (andIncrement2 < y11Var.o()) {
                                                        a6aVar.b();
                                                    }
                                                    rk1Var4 = a6aVar;
                                                } else if (C2 != a21.n) {
                                                    a6aVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        rk1Var.b();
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
                            rk1Var.b();
                            this.a = C;
                        }
                    } else {
                        xob.c("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
