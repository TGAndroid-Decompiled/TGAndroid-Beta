package defpackage;

import sun.misc.Unsafe;
public final class vv3 extends nca {
    public static final long f = ez.a.objectFieldOffset(vv3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    we8.b(jef.a(this.e), v1f.a(obj));
                    return;
                } else {
                    w5c.h("Already resumed");
                    return;
                }
            }
            vv3 vv3Var = this;
            if (unsafe.compareAndSwapInt(vv3Var, j, 0, 2)) {
                return;
            }
            this = vv3Var;
        }
    }
}
