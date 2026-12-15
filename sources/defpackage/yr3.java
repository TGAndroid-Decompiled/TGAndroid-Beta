package defpackage;

import sun.misc.Unsafe;
public final class yr3 extends g3a {
    public static final long f = cy.a.objectFieldOffset(yr3.class.getDeclaredField("_decision$volatile"));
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
                    vhc.c(d1f.a(this.e), bae.a(obj));
                    return;
                } else {
                    prb.b("Already resumed");
                    return;
                }
            }
            yr3 yr3Var = this;
            if (unsafe.compareAndSwapInt(yr3Var, j, 0, 2)) {
                return;
            }
            this = yr3Var;
        }
    }
}
