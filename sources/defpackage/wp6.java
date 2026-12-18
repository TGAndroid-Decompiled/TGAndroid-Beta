package defpackage;

import sun.misc.Unsafe;
public abstract class wp6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = ey.a;
        a = unsafe.objectFieldOffset(wp6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(wp6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(wp6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(wp6 wp6Var, int i) {
        wp6 wp6Var2;
        wp6 wp6Var3;
        while (true) {
            wp6 h = this.h();
            if (h instanceof dj6) {
                if ((((dj6) h).d & i) == 0 && h.c(wp6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = ey.a;
            unsafe.putObjectVolatile(wp6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(wp6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ey.a;
                wp6Var2 = this;
                wp6Var3 = wp6Var;
                if (unsafe2.compareAndSwapObject(h, a, wp6Var2, wp6Var3)) {
                    wp6Var3.e(wp6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != wp6Var2) {
                    break;
                } else {
                    this = wp6Var2;
                    wp6Var = wp6Var3;
                }
            }
            this = wp6Var2;
            wp6Var = wp6Var3;
        }
    }

    public final defpackage.wp6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp6.d():wp6");
    }

    public final void e(wp6 wp6Var) {
        wp6 wp6Var2;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = b;
            wp6 wp6Var3 = (wp6) unsafe.getObjectVolatile(wp6Var, j);
            if (this.f() != wp6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ey.a;
                wp6Var2 = this;
                wp6 wp6Var4 = wp6Var;
                if (unsafe2.compareAndSwapObject(wp6Var4, b, wp6Var3, wp6Var2)) {
                    if (wp6Var2.i()) {
                        wp6Var4.d();
                        return;
                    }
                    return;
                }
                wp6Var = wp6Var4;
                if (unsafe2.getObjectVolatile(wp6Var4, j) != wp6Var3) {
                    break;
                }
                this = wp6Var2;
            }
            this = wp6Var2;
        }
    }

    public final Object f() {
        return ey.a.getObjectVolatile(this, a);
    }

    public final wp6 g() {
        dq9 dq9Var;
        Object f = f();
        if (f instanceof dq9) {
            dq9Var = (dq9) f;
        } else {
            dq9Var = null;
        }
        if (dq9Var != null) {
            return dq9Var.a;
        }
        f.getClass();
        return (wp6) f;
    }

    public final wp6 h() {
        wp6 d = d();
        if (d == null) {
            Unsafe unsafe = ey.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                wp6 wp6Var = (wp6) objectVolatile;
                if (!wp6Var.i()) {
                    return wp6Var;
                }
                objectVolatile = ey.a.getObjectVolatile(wp6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof dq9;
    }

    public String toString() {
        return new ic9(this, md3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + md3.a(this);
    }
}
