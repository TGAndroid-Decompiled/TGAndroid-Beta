package defpackage;

import sun.misc.Unsafe;
public final class yh2 extends ly5 {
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
        vy5 j = j();
        jb1 jb1Var = this.e;
        Throwable p = jb1Var.p(j);
        if (jb1Var.w()) {
            fq3 fq3Var = (fq3) jb1Var.d;
            long j2 = fq3.n;
            loop0: while (true) {
                Object objectVolatile = dx.a.getObjectVolatile(fq3Var, j2);
                yd3 yd3Var = ucc.b;
                if (vu5.a(objectVolatile, yd3Var)) {
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(fq3Var, fq3.n, yd3Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(fq3Var, j2) == yd3Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = dx.a;
                        if (unsafe2.compareAndSwapObject(fq3Var, fq3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(fq3Var, j2) == objectVolatile);
                }
            }
        }
        jb1Var.m(p);
        if (!jb1Var.w()) {
            jb1Var.n();
        }
    }
}
