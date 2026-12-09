package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class xp7 extends ica implements vp7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(xp7.class, Object.class, "owner$volatile");
    public static final long i = cy.a.objectFieldOffset(xp7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = xod.a;

    public final boolean c() {
        if (Math.max(cy.a.getIntVolatile(this, ica.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(gz2 gz2Var) {
        boolean e = e();
        whc whcVar = whc.a;
        if (!e) {
            gc1 a = o4e.a(ize.a(gz2Var));
            try {
                a(new wp7(this, a));
                Object q = a.q();
                c03 c03Var = c03.a;
                if (q != c03Var) {
                    q = whcVar;
                }
                if (q == c03Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return whcVar;
    }

    public final boolean e() {
        xp7 xp7Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = ica.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    long j2 = ica.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        xp7 xp7Var2 = this;
                        xp7Var = xp7Var2;
                        if (!unsafe2.compareAndSwapInt(xp7Var2, j2, intVolatile2, 1)) {
                            this = xp7Var;
                        }
                    } else {
                        xp7Var = this;
                        break;
                    }
                }
            } else {
                xp7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(xp7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(xp7Var, i, (Object) null);
                    return true;
                }
            }
            this = xp7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = cy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            sv2 sv2Var = xod.a;
            if (objectVolatile != sv2Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    xp7 xp7Var = this;
                    if (unsafe2.compareAndSwapObject(xp7Var, i, objectVolatile, sv2Var)) {
                        xp7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(xp7Var, j) != objectVolatile) {
                        this = xp7Var;
                        break;
                    } else {
                        this = xp7Var;
                    }
                }
            }
        }
        bqb.d("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + ub3.a(this) + "[isLocked=" + c() + ",owner=" + cy.a.getObjectVolatile(this, i) + ']';
    }
}
