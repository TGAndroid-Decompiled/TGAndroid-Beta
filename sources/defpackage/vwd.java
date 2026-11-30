package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class vwd {
    public static Object a(ft4 ft4Var) {
        long j;
        hq2 hq2Var;
        Thread currentThread = Thread.currentThread();
        zj2 zj2Var = zj2.b;
        i54 a = stb.a();
        vx2 a2 = d7e.a(d34.a, a, true);
        zc3 zc3Var = lp3.a;
        if (a2 != zc3Var && a2.get(zj2Var) == null) {
            a2 = a2.plus(zc3Var);
        }
        pk0 pk0Var = new pk0(a2, currentThread, a);
        pk0Var.R(gy2.a, pk0Var, ft4Var);
        i54 i54Var = pk0Var.f;
        if (i54Var != null) {
            int i = i54.f;
            i54Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (i54Var != null) {
                    j = i54Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (pk0Var.v() instanceof gq5) {
                    LockSupport.parkNanos(pk0Var, j);
                } else {
                    Object a3 = vhd.a(pk0Var.v());
                    if (a3 instanceof hq2) {
                        hq2Var = (hq2) a3;
                    } else {
                        hq2Var = null;
                    }
                    if (hq2Var == null) {
                        return a3;
                    }
                    throw hq2Var.a;
                }
            } finally {
                if (i54Var != null) {
                    int i2 = i54.f;
                    i54Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pk0Var.i(interruptedException);
        throw interruptedException;
    }
}
