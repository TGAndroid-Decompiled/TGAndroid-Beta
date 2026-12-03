package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class yn7 extends u9a implements wn7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(yn7.class, Object.class, "owner$volatile");
    public static final long i = qx.a.objectFieldOffset(yn7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = jmd.a;

    public final boolean c() {
        if (Math.max(qx.a.getIntVolatile(this, u9a.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(wy2 wy2Var) {
        boolean e = e();
        ffc ffcVar = ffc.a;
        if (!e) {
            vb1 a = a2e.a(qwe.a(wy2Var));
            try {
                a(new xn7(this, a));
                Object q = a.q();
                sz2 sz2Var = sz2.a;
                if (q != sz2Var) {
                    q = ffcVar;
                }
                if (q == sz2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return ffcVar;
    }

    public final boolean e() {
        yn7 yn7Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = u9a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = qx.a;
                    long j2 = u9a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        yn7 yn7Var2 = this;
                        yn7Var = yn7Var2;
                        if (!unsafe2.compareAndSwapInt(yn7Var2, j2, intVolatile2, 1)) {
                            this = yn7Var;
                        }
                    } else {
                        yn7Var = this;
                        break;
                    }
                }
            } else {
                yn7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(yn7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(yn7Var, i, (Object) null);
                    return true;
                }
            }
            this = yn7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = qx.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            hu5 hu5Var = jmd.a;
            if (objectVolatile != hu5Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = qx.a;
                    yn7 yn7Var = this;
                    if (unsafe2.compareAndSwapObject(yn7Var, i, objectVolatile, hu5Var)) {
                        yn7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(yn7Var, j) != objectVolatile) {
                        this = yn7Var;
                        break;
                    } else {
                        this = yn7Var;
                    }
                }
            }
        }
        jnb.g("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + kb3.a(this) + "[isLocked=" + c() + ",owner=" + qx.a.getObjectVolatile(this, i) + ']';
    }
}
