package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class yq8 extends c2 implements ze1, z6a {
    public final a11 e;

    public yq8(vx2 vx2Var, a11 a11Var) {
        super(vx2Var, true);
        this.e = a11Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            pge.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        xbc xbcVar = (xbc) obj;
        this.e.c(null, false);
    }

    public final void S(p23 p23Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        a11 a11Var = this.e;
        a11Var.getClass();
        long j = a11.s;
        do {
            unsafe = ex.a;
            if (unsafe.compareAndSwapObject(a11Var, a11.s, (Object) null, p23Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(a11Var, j) == null);
        while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(a11Var, j);
            px5 px5Var = c11.q;
            if (objectVolatile == px5Var) {
                px5 px5Var2 = c11.r;
                do {
                    unsafe2 = ex.a;
                    if (unsafe2.compareAndSwapObject(a11Var, a11.s, px5Var, px5Var2)) {
                        p23Var.invoke(a11Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(a11Var, j) == px5Var);
            } else if (objectVolatile == c11.r) {
                wtb.i("Another handler was already registered and successfully invoked");
                return;
            } else {
                kr5.h(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(ix2 ix2Var, Object obj) {
        return this.e.a(ix2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new gw5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(xbc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = tw5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
