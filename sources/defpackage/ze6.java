package defpackage;

import sun.misc.Unsafe;
public abstract class ze6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = ex.a;
        a = unsafe.objectFieldOffset(ze6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ze6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(ze6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(ze6 ze6Var, int i) {
        ze6 ze6Var2;
        ze6 ze6Var3;
        while (true) {
            ze6 h = this.h();
            if (h instanceof j86) {
                if ((((j86) h).d & i) == 0 && h.c(ze6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = ex.a;
            unsafe.putObjectVolatile(ze6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(ze6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ex.a;
                ze6Var2 = this;
                ze6Var3 = ze6Var;
                if (unsafe2.compareAndSwapObject(h, a, ze6Var2, ze6Var3)) {
                    ze6Var3.e(ze6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != ze6Var2) {
                    break;
                } else {
                    this = ze6Var2;
                    ze6Var = ze6Var3;
                }
            }
            this = ze6Var2;
            ze6Var = ze6Var3;
        }
    }

    public final defpackage.ze6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze6.d():ze6");
    }

    public final void e(ze6 ze6Var) {
        ze6 ze6Var2;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            ze6 ze6Var3 = (ze6) unsafe.getObjectVolatile(ze6Var, j);
            if (this.f() != ze6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                ze6Var2 = this;
                ze6 ze6Var4 = ze6Var;
                if (unsafe2.compareAndSwapObject(ze6Var4, b, ze6Var3, ze6Var2)) {
                    if (ze6Var2.i()) {
                        ze6Var4.d();
                        return;
                    }
                    return;
                }
                ze6Var = ze6Var4;
                if (unsafe2.getObjectVolatile(ze6Var4, j) != ze6Var3) {
                    break;
                }
                this = ze6Var2;
            }
            this = ze6Var2;
        }
    }

    public final Object f() {
        return ex.a.getObjectVolatile(this, a);
    }

    public final ze6 g() {
        nc9 nc9Var;
        Object f = f();
        if (f instanceof nc9) {
            nc9Var = (nc9) f;
        } else {
            nc9Var = null;
        }
        if (nc9Var != null) {
            return nc9Var.a;
        }
        f.getClass();
        return (ze6) f;
    }

    public final ze6 h() {
        ze6 d = d();
        if (d == null) {
            Unsafe unsafe = ex.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                ze6 ze6Var = (ze6) objectVolatile;
                if (!ze6Var.i()) {
                    return ze6Var;
                }
                objectVolatile = ex.a.getObjectVolatile(ze6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof nc9;
    }

    public String toString() {
        return new oy8(this, u93.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + u93.a(this);
    }
}
