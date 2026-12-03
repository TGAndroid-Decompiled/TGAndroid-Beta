package defpackage;

import sun.misc.Unsafe;
public abstract class xh6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = rx.a;
        a = unsafe.objectFieldOffset(xh6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(xh6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(xh6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(xh6 xh6Var, int i) {
        xh6 xh6Var2;
        xh6 xh6Var3;
        while (true) {
            xh6 h = this.h();
            if (h instanceof fb6) {
                if ((((fb6) h).d & i) == 0 && h.c(xh6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = rx.a;
            unsafe.putObjectVolatile(xh6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(xh6Var, j, this);
            while (true) {
                Unsafe unsafe2 = rx.a;
                xh6Var2 = this;
                xh6Var3 = xh6Var;
                if (unsafe2.compareAndSwapObject(h, a, xh6Var2, xh6Var3)) {
                    xh6Var3.e(xh6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != xh6Var2) {
                    break;
                } else {
                    this = xh6Var2;
                    xh6Var = xh6Var3;
                }
            }
            this = xh6Var2;
            xh6Var = xh6Var3;
        }
    }

    public final defpackage.xh6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh6.d():xh6");
    }

    public final void e(xh6 xh6Var) {
        xh6 xh6Var2;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            xh6 xh6Var3 = (xh6) unsafe.getObjectVolatile(xh6Var, j);
            if (this.f() != xh6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                xh6Var2 = this;
                xh6 xh6Var4 = xh6Var;
                if (unsafe2.compareAndSwapObject(xh6Var4, b, xh6Var3, xh6Var2)) {
                    if (xh6Var2.i()) {
                        xh6Var4.d();
                        return;
                    }
                    return;
                }
                xh6Var = xh6Var4;
                if (unsafe2.getObjectVolatile(xh6Var4, j) != xh6Var3) {
                    break;
                }
                this = xh6Var2;
            }
            this = xh6Var2;
        }
    }

    public final Object f() {
        return rx.a.getObjectVolatile(this, a);
    }

    public final xh6 g() {
        pf9 pf9Var;
        Object f = f();
        if (f instanceof pf9) {
            pf9Var = (pf9) f;
        } else {
            pf9Var = null;
        }
        if (pf9Var != null) {
            return pf9Var.a;
        }
        f.getClass();
        return (xh6) f;
    }

    public final xh6 h() {
        xh6 d = d();
        if (d == null) {
            Unsafe unsafe = rx.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                xh6 xh6Var = (xh6) objectVolatile;
                if (!xh6Var.i()) {
                    return xh6Var;
                }
                objectVolatile = rx.a.getObjectVolatile(xh6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof pf9;
    }

    public String toString() {
        return new s19(this, lb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + lb3.a(this);
    }
}
