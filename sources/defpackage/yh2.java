package defpackage;

import sun.misc.Unsafe;
public final class yh2 extends ky5 {
    public final jb1 e;

    public yh2(jb1 jb1Var) {
        this.e = jb1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        uy5 j = j();
        jb1 jb1Var = this.e;
        Throwable p = jb1Var.p(j);
        if (jb1Var.w()) {
            eq3 eq3Var = (eq3) jb1Var.d;
            long j2 = eq3.n;
            loop0: while (true) {
                Object objectVolatile = dx.a.getObjectVolatile(eq3Var, j2);
                yd3 yd3Var = rcc.b;
                if (uu5.a(objectVolatile, yd3Var)) {
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(eq3Var, eq3.n, yd3Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(eq3Var, j2) == yd3Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = dx.a;
                        if (unsafe2.compareAndSwapObject(eq3Var, eq3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(eq3Var, j2) == objectVolatile);
                }
            }
        }
        jb1Var.m(p);
        if (!jb1Var.w()) {
            jb1Var.n();
        }
    }
}
