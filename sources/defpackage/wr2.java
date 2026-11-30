package defpackage;

import sun.misc.Unsafe;
public abstract class wr2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = ex.a;
        a = unsafe.objectFieldOffset(wr2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(wr2.class.getDeclaredField("_prev$volatile"));
    }

    public wr2(s1a s1aVar) {
        this._prev$volatile = s1aVar;
    }

    public final void b() {
        ex.a.putObjectVolatile(this, b, (Object) null);
    }

    public final wr2 c() {
        Object objectVolatile = ex.a.getObjectVolatile(this, a);
        if (objectVolatile == ce3.a) {
            return null;
        }
        return (wr2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        wr2 wr2Var;
        wr2 wr2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ex.a;
            long j = b;
            wr2 wr2Var3 = (wr2) unsafe2.getObjectVolatile(this, j);
            while (wr2Var3 != null && wr2Var3.d()) {
                wr2Var3 = (wr2) ex.a.getObjectVolatile(wr2Var3, j);
            }
            wr2 c2 = c();
            c2.getClass();
            do {
                wr2Var = c2;
                if (!wr2Var.d()) {
                    break;
                }
                c2 = wr2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ex.a.getObjectVolatile(wr2Var, j);
                if (((wr2) objectVolatile) == null) {
                    wr2Var2 = null;
                } else {
                    wr2Var2 = wr2Var3;
                }
                do {
                    unsafe = ex.a;
                    if (unsafe.compareAndSwapObject(wr2Var, b, objectVolatile, wr2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(wr2Var, j) == objectVolatile);
            }
            if (wr2Var3 != null) {
                unsafe.putObjectVolatile(wr2Var3, a, wr2Var);
            }
            if (!wr2Var.d() || wr2Var.c() == null) {
                if (wr2Var3 == null || !wr2Var3.d()) {
                    return;
                }
            }
        }
    }
}
