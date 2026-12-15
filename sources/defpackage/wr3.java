package defpackage;

import sun.misc.Unsafe;
public final class wr3 extends d3a {
    public static final long f = cy.a.objectFieldOffset(wr3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    ohc.c(t0f.a(this.e), r9e.a(obj));
                    return;
                } else {
                    irb.b("Already resumed");
                    return;
                }
            }
            wr3 wr3Var = this;
            if (unsafe.compareAndSwapInt(wr3Var, j, 0, 2)) {
                return;
            }
            this = wr3Var;
        }
    }
}
