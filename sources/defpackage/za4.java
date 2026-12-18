package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class za4 extends ua4 implements fj3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = ey.a;
        r = unsafe.objectFieldOffset(za4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(za4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(za4.class.getDeclaredField("_isCompleted$volatile"));
    }

    public tu3 a(long j, ibc ibcVar, i13 i13Var) {
        return rf3.a.a(j, ibcVar, i13Var);
    }

    @Override
    public final void b(long j, ad1 ad1Var) {
        long j2 = 0;
        if (j > 0) {
            if (j >= 9223372036854L) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = 1000000 * j;
            }
        }
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            va4 va4Var = new va4(this, j2 + nanoTime, ad1Var);
            s(nanoTime, va4Var);
            ad1Var.v(new vc1(va4Var, (byte) 2));
        }
    }

    @Override
    public final void c(i13 i13Var, Runnable runnable) {
        m(runnable);
    }

    @Override
    public final long k() {
        Unsafe unsafe;
        xa4 xa4Var;
        za4 za4Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        cv3 cv3Var = czd.b;
        long j2 = r;
        if (!l()) {
            n();
            loop0: while (true) {
                unsafe = ey.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                xa4Var = null;
                if (objectVolatile == null) {
                    za4Var = this;
                    break;
                } else if (objectVolatile instanceof zp6) {
                    zp6 zp6Var = (zp6) objectVolatile;
                    Object d = zp6Var.d();
                    if (d != zp6.e) {
                        Runnable runnable2 = (Runnable) d;
                        za4Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    zp6 c = zp6Var.c();
                    while (true) {
                        Unsafe unsafe3 = ey.a;
                        za4Var = this;
                        if (!unsafe3.compareAndSwapObject(za4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(za4Var, j2) == objectVolatile) {
                            this = za4Var;
                        }
                    }
                    this = za4Var;
                } else {
                    za4Var = this;
                    if (objectVolatile == cv3Var) {
                        break;
                    }
                    do {
                        unsafe2 = ey.a;
                        if (unsafe2.compareAndSwapObject(za4Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(za4Var, j2) == objectVolatile);
                    this = za4Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            lt ltVar = za4Var.e;
            if (ltVar == null || ltVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(za4Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof zp6) {
                        long longVolatile = unsafe2.getLongVolatile((zp6) objectVolatile2, zp6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == cv3Var) {
                        return Long.MAX_VALUE;
                    }
                }
                ya4 ya4Var = (ya4) unsafe.getObjectVolatile(za4Var, h);
                if (ya4Var != null) {
                    synchronized (ya4Var) {
                        xa4[] xa4VarArr = ya4Var.a;
                        if (xa4VarArr != null) {
                            xa4Var = xa4VarArr[0];
                        }
                    }
                    if (xa4Var != null) {
                        long nanoTime = xa4Var.a - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void m(Runnable runnable) {
        n();
        if (o(runnable)) {
            Thread p = p();
            if (Thread.currentThread() != p) {
                LockSupport.unpark(p);
                return;
            }
            return;
        }
        qf3.w.m(runnable);
    }

    public final void n() {
        xa4 xa4Var;
        xa4 xa4Var2;
        boolean z;
        ya4 ya4Var = (ya4) ey.a.getObjectVolatile(this, h);
        if (ya4Var == null || ya4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (ya4Var) {
                xa4[] xa4VarArr = ya4Var.a;
                xa4Var = null;
                if (xa4VarArr != null) {
                    xa4Var2 = xa4VarArr[0];
                } else {
                    xa4Var2 = null;
                }
                if (xa4Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - xa4Var2.a >= 0) {
                        z = o(xa4Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        xa4Var = ya4Var.d(0);
                    }
                    continue;
                }
            }
        } while (xa4Var != null);
    }

    public final boolean o(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za4.o(java.lang.Runnable):boolean");
    }

    public abstract Thread p();

    public final boolean q() {
        boolean z;
        lt ltVar = this.e;
        if (ltVar != null) {
            z = ltVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = ey.a;
            ya4 ya4Var = (ya4) unsafe.getObjectVolatile(this, h);
            if (ya4Var != null && ya4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof zp6) {
                    long longVolatile = unsafe.getLongVolatile((zp6) objectVolatile, zp6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == czd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void r(long j, xa4 xa4Var) {
        qf3.w.s(j, xa4Var);
    }

    public final void s(long j, xa4 xa4Var) {
        za4 za4Var;
        int c;
        Unsafe unsafe;
        Thread p;
        long j2 = h;
        Unsafe unsafe2 = ey.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            za4Var = this;
            c = 1;
        } else {
            ya4 ya4Var = (ya4) unsafe2.getObjectVolatile(this, j2);
            if (ya4Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = ey.a;
                    za4Var = this;
                    if (unsafe.compareAndSwapObject(za4Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(za4Var, j2) != null) {
                        break;
                    }
                    this = za4Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(za4Var, j2);
                objectVolatile.getClass();
                ya4Var = (ya4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                za4Var = this;
            }
            c = xa4Var.c(j, ya4Var, za4Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    wzb.b("unexpected result");
                    return;
                }
                return;
            }
            za4Var.r(j, xa4Var);
            return;
        }
        ya4 ya4Var2 = (ya4) unsafe2.getObjectVolatile(za4Var, j2);
        xa4 xa4Var2 = null;
        if (ya4Var2 != null) {
            synchronized (ya4Var2) {
                xa4[] xa4VarArr = ya4Var2.a;
                if (xa4VarArr != null) {
                    xa4Var2 = xa4VarArr[0];
                }
            }
        }
        if (xa4Var2 == xa4Var && Thread.currentThread() != (p = za4Var.p())) {
            LockSupport.unpark(p);
        }
    }

    @Override
    public void shutdown() {
        cv3 cv3Var;
        Unsafe unsafe;
        xa4 xa4Var;
        t9c.a.set(null);
        ey.a.putIntVolatile(this, n, 1);
        cv3 cv3Var2 = czd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ey.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                cv3Var = cv3Var2;
                if (objectVolatile instanceof zp6) {
                    ((zp6) objectVolatile).b();
                    break;
                } else if (objectVolatile == cv3Var) {
                    break;
                } else {
                    zp6 zp6Var = new zp6(8, true);
                    zp6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ey.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, zp6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    cv3Var2 = cv3Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    cv3Var = cv3Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, cv3Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        cv3Var2 = cv3Var;
                    }
                }
                cv3Var2 = cv3Var;
            }
        }
        do {
        } while (k() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            ya4 ya4Var = (ya4) ey.a.getObjectVolatile(this, h);
            if (ya4Var != null) {
                synchronized (ya4Var) {
                    if (ya4Var.b() > 0) {
                        xa4Var = ya4Var.d(0);
                    } else {
                        xa4Var = null;
                    }
                }
                if (xa4Var != null) {
                    r(nanoTime, xa4Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
