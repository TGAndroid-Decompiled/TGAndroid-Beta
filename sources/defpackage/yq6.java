package defpackage;

import sun.misc.Unsafe;
public abstract class yq6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = cz.a;
        a = unsafe.objectFieldOffset(yq6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(yq6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(yq6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(yq6 yq6Var, int i) {
        yq6 yq6Var2;
        yq6 yq6Var3;
        while (true) {
            yq6 h = this.h();
            if (h instanceof gk6) {
                if ((((gk6) h).d & i) == 0 && h.c(yq6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = cz.a;
            unsafe.putObjectVolatile(yq6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(yq6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cz.a;
                yq6Var2 = this;
                yq6Var3 = yq6Var;
                if (unsafe2.compareAndSwapObject(h, a, yq6Var2, yq6Var3)) {
                    yq6Var3.e(yq6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != yq6Var2) {
                    break;
                } else {
                    this = yq6Var2;
                    yq6Var = yq6Var3;
                }
            }
            this = yq6Var2;
            yq6Var = yq6Var3;
        }
    }

    public final defpackage.yq6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq6.d():yq6");
    }

    public final void e(yq6 yq6Var) {
        yq6 yq6Var2;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            yq6 yq6Var3 = (yq6) unsafe.getObjectVolatile(yq6Var, j);
            if (this.f() != yq6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                yq6Var2 = this;
                yq6 yq6Var4 = yq6Var;
                if (unsafe2.compareAndSwapObject(yq6Var4, b, yq6Var3, yq6Var2)) {
                    if (yq6Var2.i()) {
                        yq6Var4.d();
                        return;
                    }
                    return;
                }
                yq6Var = yq6Var4;
                if (unsafe2.getObjectVolatile(yq6Var4, j) != yq6Var3) {
                    break;
                }
                this = yq6Var2;
            }
            this = yq6Var2;
        }
    }

    public final Object f() {
        return cz.a.getObjectVolatile(this, a);
    }

    public final yq6 g() {
        pr9 pr9Var;
        Object f = f();
        if (f instanceof pr9) {
            pr9Var = (pr9) f;
        } else {
            pr9Var = null;
        }
        if (pr9Var != null) {
            return pr9Var.a;
        }
        f.getClass();
        return (yq6) f;
    }

    public final yq6 h() {
        yq6 d = d();
        if (d == null) {
            Unsafe unsafe = cz.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                yq6 yq6Var = (yq6) objectVolatile;
                if (!yq6Var.i()) {
                    return yq6Var;
                }
                objectVolatile = cz.a.getObjectVolatile(yq6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof pr9;
    }

    public String toString() {
        return new wd9(this, ie3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ie3.a(this);
    }
}
