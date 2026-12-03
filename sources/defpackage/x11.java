package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class x11 implements ruc {
    public Object a = a21.p;
    public wb1 b;
    public final y11 c;

    public x11(y11 y11Var) {
        this.c = y11Var;
    }

    @Override
    public final void a(s4a s4aVar, int i) {
        wb1 wb1Var = this.b;
        if (wb1Var != null) {
            wb1Var.a(s4aVar, i);
        }
    }

    public final Object b(ip4 ip4Var) {
        sk1 sk1Var;
        sk1 sk1Var2;
        Object obj = this.a;
        boolean z = true;
        if (obj == a21.p || obj == a21.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = y11.f;
            y11 y11Var = this.c;
            sk1 sk1Var3 = (sk1) atomicReferenceFieldUpdater.get(y11Var);
            while (true) {
                if (y11Var.s()) {
                    this.a = a21.l;
                    Throwable k = y11Var.k();
                    if (k == null) {
                        z = false;
                    } else {
                        int i = dwa.a;
                        throw k;
                    }
                } else {
                    long andIncrement = y11.c.getAndIncrement(y11Var);
                    long j = a21.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (sk1Var3.d != j2) {
                        sk1 h = y11Var.h(j2, sk1Var3);
                        if (h != null) {
                            sk1Var = h;
                        } else {
                            continue;
                        }
                    } else {
                        sk1Var = sk1Var3;
                    }
                    Object C = y11Var.C(sk1Var, i2, andIncrement, null);
                    ju5 ju5Var = a21.m;
                    if (C != ju5Var) {
                        ju5 ju5Var2 = a21.o;
                        if (C == ju5Var2) {
                            if (andIncrement < y11Var.o()) {
                                sk1Var.b();
                            }
                            sk1Var3 = sk1Var;
                        } else if (C == a21.n) {
                            wb1 a = a2e.a(qwe.a(ip4Var));
                            try {
                                this.b = a;
                                Object C2 = y11Var.C(sk1Var, i2, andIncrement, this);
                                if (C2 == ju5Var) {
                                    a(sk1Var, i2);
                                } else {
                                    if (C2 == ju5Var2) {
                                        if (andIncrement < y11Var.o()) {
                                            sk1Var.b();
                                        }
                                        sk1 sk1Var4 = (sk1) y11.f.get(y11Var);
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
                                                    wb1Var.resumeWith(new rj9(k2));
                                                }
                                            } else {
                                                long andIncrement2 = y11.c.getAndIncrement(y11Var);
                                                long j3 = a21.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (sk1Var4.d != j4) {
                                                    sk1 h2 = y11Var.h(j4, sk1Var4);
                                                    if (h2 != null) {
                                                        sk1Var2 = h2;
                                                    } else {
                                                        continue;
                                                    }
                                                } else {
                                                    sk1Var2 = sk1Var4;
                                                }
                                                C2 = y11Var.C(sk1Var2, i3, andIncrement2, this);
                                                s4a s4aVar = sk1Var2;
                                                if (C2 == a21.m) {
                                                    a(s4aVar, i3);
                                                    break;
                                                } else if (C2 == a21.o) {
                                                    if (andIncrement2 < y11Var.o()) {
                                                        s4aVar.b();
                                                    }
                                                    sk1Var4 = s4aVar;
                                                } else if (C2 != a21.n) {
                                                    s4aVar.b();
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            }
                                        }
                                    } else {
                                        sk1Var.b();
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
                            sk1Var.b();
                            this.a = C;
                        }
                    } else {
                        knb.g("unreachable");
                        return null;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
