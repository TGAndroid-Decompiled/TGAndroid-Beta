package defpackage;

import sun.misc.Unsafe;
public class xp6 {
    public static final long a = ey.a.objectFieldOffset(xp6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new zp6(8, false);

    public final boolean a(Runnable runnable) {
        xp6 xp6Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = a;
            zp6 zp6Var = (zp6) unsafe.getObjectVolatile(this, j);
            int a2 = zp6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    xp6Var = this;
                } else {
                    return false;
                }
            } else {
                zp6 c = zp6Var.c();
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    xp6Var = this;
                    if (!unsafe2.compareAndSwapObject(xp6Var, a, zp6Var, c) && unsafe2.getObjectVolatile(xp6Var, j) == zp6Var) {
                        this = xp6Var;
                    }
                }
            }
            this = xp6Var;
        }
    }

    public final void b() {
        xp6 xp6Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = a;
            zp6 zp6Var = (zp6) unsafe.getObjectVolatile(this, j);
            if (zp6Var.b()) {
                return;
            }
            zp6 c = zp6Var.c();
            while (true) {
                xp6Var = this;
                if (!ey.a.compareAndSwapObject(xp6Var, a, zp6Var, c) && ey.a.getObjectVolatile(xp6Var, j) == zp6Var) {
                    this = xp6Var;
                }
            }
            this = xp6Var;
        }
    }

    public final int c() {
        zp6 zp6Var = (zp6) ey.a.getObjectVolatile(this, a);
        zp6Var.getClass();
        long longVolatile = ey.a.getLongVolatile(zp6Var, zp6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        xp6 xp6Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = a;
            zp6 zp6Var = (zp6) unsafe.getObjectVolatile(this, j);
            Object d = zp6Var.d();
            if (d != zp6.e) {
                return d;
            }
            zp6 c = zp6Var.c();
            while (true) {
                xp6Var = this;
                if (!ey.a.compareAndSwapObject(xp6Var, a, zp6Var, c) && ey.a.getObjectVolatile(xp6Var, j) == zp6Var) {
                    this = xp6Var;
                }
            }
            this = xp6Var;
        }
    }
}
