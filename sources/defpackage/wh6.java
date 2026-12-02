package defpackage;

import sun.misc.Unsafe;
public abstract class wh6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = qx.a;
        a = unsafe.objectFieldOffset(wh6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(wh6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(wh6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(wh6 wh6Var, int i) {
        wh6 wh6Var2;
        wh6 wh6Var3;
        while (true) {
            wh6 h = this.h();
            if (h instanceof eb6) {
                if ((((eb6) h).d & i) == 0 && h.c(wh6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = qx.a;
            unsafe.putObjectVolatile(wh6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(wh6Var, j, this);
            while (true) {
                Unsafe unsafe2 = qx.a;
                wh6Var2 = this;
                wh6Var3 = wh6Var;
                if (unsafe2.compareAndSwapObject(h, a, wh6Var2, wh6Var3)) {
                    wh6Var3.e(wh6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != wh6Var2) {
                    break;
                } else {
                    this = wh6Var2;
                    wh6Var = wh6Var3;
                }
            }
            this = wh6Var2;
            wh6Var = wh6Var3;
        }
    }

    public final defpackage.wh6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh6.d():wh6");
    }

    public final void e(wh6 wh6Var) {
        wh6 wh6Var2;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            wh6 wh6Var3 = (wh6) unsafe.getObjectVolatile(wh6Var, j);
            if (this.f() != wh6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                wh6Var2 = this;
                wh6 wh6Var4 = wh6Var;
                if (unsafe2.compareAndSwapObject(wh6Var4, b, wh6Var3, wh6Var2)) {
                    if (wh6Var2.i()) {
                        wh6Var4.d();
                        return;
                    }
                    return;
                }
                wh6Var = wh6Var4;
                if (unsafe2.getObjectVolatile(wh6Var4, j) != wh6Var3) {
                    break;
                }
                this = wh6Var2;
            }
            this = wh6Var2;
        }
    }

    public final Object f() {
        return qx.a.getObjectVolatile(this, a);
    }

    public final wh6 g() {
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
        return (wh6) f;
    }

    public final wh6 h() {
        wh6 d = d();
        if (d == null) {
            Unsafe unsafe = qx.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                wh6 wh6Var = (wh6) objectVolatile;
                if (!wh6Var.i()) {
                    return wh6Var;
                }
                objectVolatile = qx.a.getObjectVolatile(wh6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof pf9;
    }

    public String toString() {
        return new s19(this, kb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + kb3.a(this);
    }
}
