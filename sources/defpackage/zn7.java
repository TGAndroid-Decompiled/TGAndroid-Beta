package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class zn7 extends v9a implements xn7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(zn7.class, Object.class, "owner$volatile");
    public static final long i = rx.a.objectFieldOffset(zn7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = jmd.a;

    public final boolean c() {
        if (Math.max(rx.a.getIntVolatile(this, v9a.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(xy2 xy2Var) {
        boolean e = e();
        gfc gfcVar = gfc.a;
        if (!e) {
            wb1 a = a2e.a(qwe.a(xy2Var));
            try {
                a(new yn7(this, a));
                Object q = a.q();
                tz2 tz2Var = tz2.a;
                if (q != tz2Var) {
                    q = gfcVar;
                }
                if (q == tz2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return gfcVar;
    }

    public final boolean e() {
        zn7 zn7Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = v9a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    long j2 = v9a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        zn7 zn7Var2 = this;
                        zn7Var = zn7Var2;
                        if (!unsafe2.compareAndSwapInt(zn7Var2, j2, intVolatile2, 1)) {
                            this = zn7Var;
                        }
                    } else {
                        zn7Var = this;
                        break;
                    }
                }
            } else {
                zn7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(zn7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(zn7Var, i, (Object) null);
                    return true;
                }
            }
            this = zn7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = rx.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            ju5 ju5Var = jmd.a;
            if (objectVolatile != ju5Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    zn7 zn7Var = this;
                    if (unsafe2.compareAndSwapObject(zn7Var, i, objectVolatile, ju5Var)) {
                        zn7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(zn7Var, j) != objectVolatile) {
                        this = zn7Var;
                        break;
                    } else {
                        this = zn7Var;
                    }
                }
            }
        }
        knb.g("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + lb3.a(this) + "[isLocked=" + c() + ",owner=" + rx.a.getObjectVolatile(this, i) + ']';
    }
}
