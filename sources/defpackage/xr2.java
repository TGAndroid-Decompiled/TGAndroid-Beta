package defpackage;

import sun.misc.Unsafe;
public abstract class xr2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = ex.a;
        a = unsafe.objectFieldOffset(xr2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(xr2.class.getDeclaredField("_prev$volatile"));
    }

    public xr2(z2a z2aVar) {
        this._prev$volatile = z2aVar;
    }

    public final void b() {
        ex.a.putObjectVolatile(this, b, (Object) null);
    }

    public final xr2 c() {
        Object objectVolatile = ex.a.getObjectVolatile(this, a);
        if (objectVolatile == fe3.a) {
            return null;
        }
        return (xr2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        xr2 xr2Var;
        xr2 xr2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ex.a;
            long j = b;
            xr2 xr2Var3 = (xr2) unsafe2.getObjectVolatile(this, j);
            while (xr2Var3 != null && xr2Var3.d()) {
                xr2Var3 = (xr2) ex.a.getObjectVolatile(xr2Var3, j);
            }
            xr2 c2 = c();
            c2.getClass();
            do {
                xr2Var = c2;
                if (!xr2Var.d()) {
                    break;
                }
                c2 = xr2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ex.a.getObjectVolatile(xr2Var, j);
                if (((xr2) objectVolatile) == null) {
                    xr2Var2 = null;
                } else {
                    xr2Var2 = xr2Var3;
                }
                do {
                    unsafe = ex.a;
                    if (unsafe.compareAndSwapObject(xr2Var, b, objectVolatile, xr2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(xr2Var, j) == objectVolatile);
            }
            if (xr2Var3 != null) {
                unsafe.putObjectVolatile(xr2Var3, a, xr2Var);
            }
            if (!xr2Var.d() || xr2Var.c() == null) {
                if (xr2Var3 == null || !xr2Var3.d()) {
                    return;
                }
            }
        }
    }
}
