package defpackage;

import sun.misc.Unsafe;
public final class zq3 extends ky9 {
    public static final long f = jy.a.objectFieldOffset(zq3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    pef.c(c1i.a(this.e), fph.a(obj));
                    return;
                } else {
                    une.b("Already resumed");
                    return;
                }
            }
            zq3 zq3Var = this;
            if (unsafe.compareAndSwapInt(zq3Var, j, 0, 2)) {
                return;
            }
            this = zq3Var;
        }
    }
}
