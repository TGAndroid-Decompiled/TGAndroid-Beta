package defpackage;

import sun.misc.Unsafe;
public final class ybc extends l86 {
    public static final long h = ez.a.objectFieldOffset(ybc.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public aw3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            ybc ybcVar = this;
            if (unsafe.compareAndSwapInt(ybcVar, h, intVolatile, 2)) {
                ybcVar.e.interrupt();
                unsafe.putIntVolatile(ybcVar, j, 3);
                return;
            }
            this = ybcVar;
        }
    }

    public final void m() {
        ybc ybcVar;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        n(intVolatile);
                        throw null;
                    }
                }
                ybcVar = this;
            } else {
                ybcVar = this;
                if (unsafe.compareAndSwapInt(ybcVar, j, intVolatile, 1)) {
                    aw3 aw3Var = ybcVar.f;
                    if (aw3Var != null) {
                        aw3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = ybcVar;
        }
    }
}
