package defpackage;

import sun.misc.Unsafe;
public class xh6 {
    public static final long a = qx.a.objectFieldOffset(xh6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new zh6(8, false);

    public final boolean a(Runnable runnable) {
        xh6 xh6Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = a;
            zh6 zh6Var = (zh6) unsafe.getObjectVolatile(this, j);
            int a2 = zh6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    xh6Var = this;
                } else {
                    return false;
                }
            } else {
                zh6 c = zh6Var.c();
                while (true) {
                    Unsafe unsafe2 = qx.a;
                    xh6Var = this;
                    if (!unsafe2.compareAndSwapObject(xh6Var, a, zh6Var, c) && unsafe2.getObjectVolatile(xh6Var, j) == zh6Var) {
                        this = xh6Var;
                    }
                }
            }
            this = xh6Var;
        }
    }

    public final void b() {
        xh6 xh6Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = a;
            zh6 zh6Var = (zh6) unsafe.getObjectVolatile(this, j);
            if (zh6Var.b()) {
                return;
            }
            zh6 c = zh6Var.c();
            while (true) {
                xh6Var = this;
                if (!qx.a.compareAndSwapObject(xh6Var, a, zh6Var, c) && qx.a.getObjectVolatile(xh6Var, j) == zh6Var) {
                    this = xh6Var;
                }
            }
            this = xh6Var;
        }
    }

    public final int c() {
        zh6 zh6Var = (zh6) qx.a.getObjectVolatile(this, a);
        zh6Var.getClass();
        long longVolatile = qx.a.getLongVolatile(zh6Var, zh6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        xh6 xh6Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = a;
            zh6 zh6Var = (zh6) unsafe.getObjectVolatile(this, j);
            Object d = zh6Var.d();
            if (d != zh6.e) {
                return d;
            }
            zh6 c = zh6Var.c();
            while (true) {
                xh6Var = this;
                if (!qx.a.compareAndSwapObject(xh6Var, a, zh6Var, c) && qx.a.getObjectVolatile(xh6Var, j) == zh6Var) {
                    this = xh6Var;
                }
            }
            this = xh6Var;
        }
    }
}
