package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class z2e {
    public static Object a(ov4 ov4Var) {
        long j;
        tr2 tr2Var;
        Thread currentThread = Thread.currentThread();
        ll2 ll2Var = ll2.b;
        e74 a = xyb.a();
        oz2 a2 = jme.a(c54.a, a, true);
        ve3 ve3Var = ir3.a;
        if (a2 != ve3Var && a2.get(ll2Var) == null) {
            a2 = a2.plus(ve3Var);
        }
        tl0 tl0Var = new tl0(a2, currentThread, a);
        tl0Var.R(zz2.a, tl0Var, ov4Var);
        e74 e74Var = tl0Var.f;
        if (e74Var != null) {
            int i = e74.f;
            e74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (e74Var != null) {
                    j = e74Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (tl0Var.v() instanceof qt5) {
                    LockSupport.parkNanos(tl0Var, j);
                } else {
                    Object a3 = qnd.a(tl0Var.v());
                    if (a3 instanceof tr2) {
                        tr2Var = (tr2) a3;
                    } else {
                        tr2Var = null;
                    }
                    if (tr2Var == null) {
                        return a3;
                    }
                    throw tr2Var.a;
                }
            } finally {
                if (e74Var != null) {
                    int i2 = e74.f;
                    e74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        tl0Var.i(interruptedException);
        throw interruptedException;
    }
}
