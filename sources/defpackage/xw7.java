package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class xw7 extends dc6 implements c15 {
    public final byte b;
    public final Serializable c;
    public final Object d;

    public xw7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        Object tm1Var;
        wm1 wm1Var;
        zbd zbdVar;
        nuc nucVar;
        Throwable th;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        nuc nucVar2 = nuc.a;
        switch (b) {
            case 0:
                if (q46.a((String) obj, ((File) serializable).getName())) {
                    x59 x59Var = (x59) obj2;
                    Object d = x59Var.d(nucVar2);
                    if (!(d instanceof um1)) {
                        nuc nucVar3 = (nuc) d;
                    } else {
                        Object obj3 = ((vm1) yie.a(new nl1(x59Var, null, (byte) 2))).a;
                    }
                }
                return nucVar2;
            default:
                Throwable th2 = (Throwable) obj;
                ((qd3) serializable).invoke(th2);
                a41 a41Var = (a41) ((omd) obj2).d;
                a41Var.c(th2, false);
                do {
                    a41Var.getClass();
                    Unsafe unsafe = ez.a;
                    long longVolatile = unsafe.getLongVolatile(a41Var, a41.y);
                    long longVolatile2 = unsafe.getLongVolatile(a41Var, a41.I);
                    if (a41Var.r(longVolatile2, true)) {
                        tm1Var = new tm1(a41Var.k());
                    } else {
                        int i = (longVolatile > (longVolatile2 & 1152921504606846975L) ? 1 : (longVolatile == (longVolatile2 & 1152921504606846975L) ? 0 : -1));
                        um1 um1Var = vm1.b;
                        if (i < 0) {
                            e36 e36Var = c41.k;
                            wm1 wm1Var2 = (wm1) unsafe.getObjectVolatile(a41Var, a41.x);
                            while (true) {
                                if (a41Var.s()) {
                                    tm1Var = new tm1(a41Var.k());
                                } else {
                                    long andIncrement = a41.c.getAndIncrement(a41Var);
                                    long j = c41.b;
                                    long j2 = andIncrement / j;
                                    int i2 = (int) (andIncrement % j);
                                    if (wm1Var2.d != j2) {
                                        wm1 h = a41Var.h(j2, wm1Var2);
                                        if (h != null) {
                                            wm1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        wm1Var = wm1Var2;
                                    }
                                    tm1Var = a41Var.C(wm1Var, i2, andIncrement, e36Var);
                                    wm1Var2 = wm1Var;
                                    if (tm1Var == c41.m) {
                                        if (e36Var instanceof zbd) {
                                            zbdVar = (zbd) e36Var;
                                        } else {
                                            zbdVar = null;
                                        }
                                        if (zbdVar != null) {
                                            zbdVar.a(wm1Var2, i2);
                                        }
                                        a41Var.F(andIncrement);
                                        wm1Var2.i();
                                    } else if (tm1Var == c41.o) {
                                        if (andIncrement < a41Var.o()) {
                                            wm1Var2.b();
                                        }
                                    } else if (tm1Var != c41.n) {
                                        wm1Var2.b();
                                    } else {
                                        w5c.h("unexpected");
                                        tm1Var = null;
                                    }
                                }
                            }
                        }
                        tm1Var = um1Var;
                    }
                    if (tm1Var instanceof um1) {
                        tm1Var = null;
                    }
                    if (tm1Var != null) {
                        ou2 ou2Var = ((vg7) tm1Var).b;
                        if (th2 == null) {
                            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                        } else {
                            th = th2;
                        }
                        ou2Var.P(th);
                        nucVar = nucVar2;
                        continue;
                    } else {
                        nucVar = null;
                        continue;
                    }
                } while (nucVar != null);
                return nucVar2;
        }
    }
}
