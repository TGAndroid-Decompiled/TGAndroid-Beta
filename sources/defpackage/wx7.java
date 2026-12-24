package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class wx7 extends xma implements ux7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(wx7.class, Object.class, "owner$volatile");
    public static final long i = ez.a.objectFieldOffset(wx7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = t3e.a;

    public final boolean c() {
        if (Math.max(ez.a.getIntVolatile(this, xma.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(x13 x13Var) {
        boolean e = e();
        nuc nucVar = nuc.a;
        if (!e) {
            zd1 a = tje.a(jef.a(x13Var));
            try {
                a(new vx7(this, a));
                Object q = a.q();
                t23 t23Var = t23.a;
                if (q != t23Var) {
                    q = nucVar;
                }
                if (q == t23Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return nucVar;
    }

    public final boolean e() {
        wx7 wx7Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = xma.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    long j2 = xma.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        wx7 wx7Var2 = this;
                        wx7Var = wx7Var2;
                        if (!unsafe2.compareAndSwapInt(wx7Var2, j2, intVolatile2, 1)) {
                            this = wx7Var;
                        }
                    } else {
                        wx7Var = this;
                        break;
                    }
                }
            } else {
                wx7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(wx7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(wx7Var, i, (Object) null);
                    return true;
                }
            }
            this = wx7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = ez.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            e36 e36Var = t3e.a;
            if (objectVolatile != e36Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    wx7 wx7Var = this;
                    if (unsafe2.compareAndSwapObject(wx7Var, i, objectVolatile, e36Var)) {
                        wx7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(wx7Var, j) != objectVolatile) {
                        this = wx7Var;
                        break;
                    } else {
                        this = wx7Var;
                    }
                }
            }
        }
        w5c.h("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + qe3.a(this) + "[isLocked=" + c() + ",owner=" + ez.a.getObjectVolatile(this, i) + ']';
    }
}
