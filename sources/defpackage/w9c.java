package defpackage;

import sun.misc.Unsafe;
public final class w9c extends d76 {
    public static final long h = ey.a.objectFieldOffset(w9c.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public tu3 f;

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
            Unsafe unsafe = ey.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            w9c w9cVar = this;
            if (unsafe.compareAndSwapInt(w9cVar, h, intVolatile, 2)) {
                w9cVar.e.interrupt();
                unsafe.putIntVolatile(w9cVar, j, 3);
                return;
            }
            this = w9cVar;
        }
    }

    public final void m() {
        w9c w9cVar;
        while (true) {
            Unsafe unsafe = ey.a;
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
                w9cVar = this;
            } else {
                w9cVar = this;
                if (unsafe.compareAndSwapInt(w9cVar, j, intVolatile, 1)) {
                    tu3 tu3Var = w9cVar.f;
                    if (tu3Var != null) {
                        tu3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = w9cVar;
        }
    }
}
