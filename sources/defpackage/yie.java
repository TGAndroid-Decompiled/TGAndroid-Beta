package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class yie {
    public static Object a(q15 q15Var) {
        long j;
        ru2 ru2Var;
        Thread currentThread = Thread.currentThread();
        bs5 bs5Var = bs5.a;
        bc4 a = vbc.a();
        k23 a2 = z2f.a(v94.a, a, true);
        mi3 mi3Var = xv3.a;
        if (a2 != mi3Var && a2.get(bs5Var) == null) {
            a2 = a2.plus(mi3Var);
        }
        qn0 qn0Var = new qn0(a2, currentThread, a);
        qn0Var.R(v23.a, qn0Var, q15Var);
        bc4 bc4Var = qn0Var.f;
        if (bc4Var != null) {
            int i = bc4.f;
            bc4Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (bc4Var != null) {
                    j = bc4Var.l();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (qn0Var.v() instanceof v16) {
                    LockSupport.parkNanos(qn0Var, j);
                } else {
                    Object a3 = e3e.a(qn0Var.v());
                    if (a3 instanceof ru2) {
                        ru2Var = (ru2) a3;
                    } else {
                        ru2Var = null;
                    }
                    if (ru2Var == null) {
                        return a3;
                    }
                    throw ru2Var.a;
                }
            } finally {
                if (bc4Var != null) {
                    int i2 = bc4.f;
                    bc4Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        qn0Var.i(interruptedException);
        throw interruptedException;
    }
}
