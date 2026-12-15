package defpackage;

import sun.misc.Unsafe;
public final class zr3 extends j3a {
    public static final long f = cy.a.objectFieldOffset(zr3.class.getDeclaredField("_decision$volatile"));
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
                    zhc.c(h1f.a(this.e), fae.a(obj));
                    return;
                } else {
                    vrb.b("Already resumed");
                    return;
                }
            }
            zr3 zr3Var = this;
            if (unsafe.compareAndSwapInt(zr3Var, j, 0, 2)) {
                return;
            }
            this = zr3Var;
        }
    }
}
