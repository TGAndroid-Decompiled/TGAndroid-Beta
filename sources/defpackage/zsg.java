package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class zsg {
    public static Object a(kx4 kx4Var) {
        long j;
        ur2 ur2Var;
        Thread currentThread = Thread.currentThread();
        dm5 dm5Var = dm5.b;
        f84 a = eme.a();
        hz2 a2 = xdh.a(z54.a, a, true);
        jf3 jf3Var = qs3.a;
        if (a2 != jf3Var && a2.get(dm5Var) == null) {
            a2 = a2.plus(jf3Var);
        }
        qm0 qm0Var = new qm0(a2, currentThread, a);
        qm0Var.R(sz2.a, qm0Var, kx4Var);
        f84 f84Var = qm0Var.f;
        if (f84Var != null) {
            int i = f84.f;
            f84Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (f84Var != null) {
                    j = f84Var.l();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (qm0Var.v() instanceof xv5) {
                    LockSupport.parkNanos(qm0Var, j);
                } else {
                    Object a3 = ycg.a(qm0Var.v());
                    if (a3 instanceof ur2) {
                        ur2Var = (ur2) a3;
                    } else {
                        ur2Var = null;
                    }
                    if (ur2Var == null) {
                        return a3;
                    }
                    throw ur2Var.a;
                }
            } finally {
                if (f84Var != null) {
                    int i2 = f84.f;
                    f84Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        qm0Var.i(interruptedException);
        throw interruptedException;
    }
}
