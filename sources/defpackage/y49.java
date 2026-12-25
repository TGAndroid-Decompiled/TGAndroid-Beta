package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class y49 extends b2 implements ai1, bma {
    public final y31 e;

    public y49(i23 i23Var, y31 y31Var) {
        super(i23Var, true);
        this.e = y31Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            m2f.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        etc etcVar = (etc) obj;
        this.e.c(null, false);
    }

    public final void S(f73 f73Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        y31 y31Var = this.e;
        y31Var.getClass();
        long j = y31.s;
        do {
            unsafe = ez.a;
            if (unsafe.compareAndSwapObject(y31Var, y31.s, (Object) null, f73Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(y31Var, j) == null);
        while (true) {
            Object objectVolatile = ez.a.getObjectVolatile(y31Var, j);
            a36 a36Var = a41.q;
            if (objectVolatile == a36Var) {
                a36 a36Var2 = a41.r;
                do {
                    unsafe2 = ez.a;
                    if (unsafe2.compareAndSwapObject(y31Var, y31.s, a36Var, a36Var2)) {
                        f73Var.invoke(y31Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(y31Var, j) == a36Var);
            } else if (objectVolatile == a41.r) {
                qac.g("Another handler was already registered and successfully invoked");
                return;
            } else {
                bf5.j(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(v13 v13Var, Object obj) {
        return this.e.a(v13Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new f86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(etc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = s86.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
