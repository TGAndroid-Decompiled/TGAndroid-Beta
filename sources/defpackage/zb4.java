package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class zb4 extends ub4 implements bk3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = cz.a;
        r = unsafe.objectFieldOffset(zb4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(zb4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(zb4.class.getDeclaredField("_isCompleted$volatile"));
    }

    public uv3 a(long j, rwd rwdVar, c23 c23Var) {
        return ng3.a.a(j, rwdVar, c23Var);
    }

    @Override
    public final void b(long j, td1 td1Var) {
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
            vb4 vb4Var = new vb4(this, j2 + nanoTime, td1Var);
            t(nanoTime, vb4Var);
            td1Var.v(new od1(vb4Var, (byte) 2));
        }
    }

    @Override
    public final void d(c23 c23Var, Runnable runnable) {
        n(runnable);
    }

    @Override
    public final long l() {
        Unsafe unsafe;
        xb4 xb4Var;
        zb4 zb4Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        dy2 dy2Var = alf.b;
        long j2 = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = cz.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                xb4Var = null;
                if (objectVolatile == null) {
                    zb4Var = this;
                    break;
                } else if (objectVolatile instanceof br6) {
                    br6 br6Var = (br6) objectVolatile;
                    Object d = br6Var.d();
                    if (d != br6.e) {
                        Runnable runnable2 = (Runnable) d;
                        zb4Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    br6 c = br6Var.c();
                    while (true) {
                        Unsafe unsafe3 = cz.a;
                        zb4Var = this;
                        if (!unsafe3.compareAndSwapObject(zb4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(zb4Var, j2) == objectVolatile) {
                            this = zb4Var;
                        }
                    }
                    this = zb4Var;
                } else {
                    zb4Var = this;
                    if (objectVolatile == dy2Var) {
                        break;
                    }
                    do {
                        unsafe2 = cz.a;
                        if (unsafe2.compareAndSwapObject(zb4Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(zb4Var, j2) == objectVolatile);
                    this = zb4Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ju juVar = zb4Var.e;
            if (juVar == null || juVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(zb4Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof br6) {
                        long longVolatile = unsafe2.getLongVolatile((br6) objectVolatile2, br6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == dy2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                yb4 yb4Var = (yb4) unsafe.getObjectVolatile(zb4Var, h);
                if (yb4Var != null) {
                    synchronized (yb4Var) {
                        xb4[] xb4VarArr = yb4Var.a;
                        if (xb4VarArr != null) {
                            xb4Var = xb4VarArr[0];
                        }
                    }
                    if (xb4Var != null) {
                        long nanoTime = xb4Var.a - System.nanoTime();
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

    public void n(Runnable runnable) {
        o();
        if (p(runnable)) {
            Thread q = q();
            if (Thread.currentThread() != q) {
                LockSupport.unpark(q);
                return;
            }
            return;
        }
        mg3.w.n(runnable);
    }

    public final void o() {
        xb4 xb4Var;
        xb4 xb4Var2;
        boolean z;
        yb4 yb4Var = (yb4) cz.a.getObjectVolatile(this, h);
        if (yb4Var == null || yb4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (yb4Var) {
                xb4[] xb4VarArr = yb4Var.a;
                xb4Var = null;
                if (xb4VarArr != null) {
                    xb4Var2 = xb4VarArr[0];
                } else {
                    xb4Var2 = null;
                }
                if (xb4Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - xb4Var2.a >= 0) {
                        z = p(xb4Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        xb4Var = yb4Var.d(0);
                    }
                    continue;
                }
            }
        } while (xb4Var != null);
    }

    public final boolean p(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb4.p(java.lang.Runnable):boolean");
    }

    public abstract Thread q();

    public final boolean r() {
        boolean z;
        ju juVar = this.e;
        if (juVar != null) {
            z = juVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = cz.a;
            yb4 yb4Var = (yb4) unsafe.getObjectVolatile(this, h);
            if (yb4Var != null && yb4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof br6) {
                    long longVolatile = unsafe.getLongVolatile((br6) objectVolatile, br6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == alf.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, xb4 xb4Var) {
        mg3.w.t(j, xb4Var);
    }

    @Override
    public void shutdown() {
        dy2 dy2Var;
        Unsafe unsafe;
        xb4 xb4Var;
        zud.a.set(null);
        cz.a.putIntVolatile(this, n, 1);
        dy2 dy2Var2 = alf.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cz.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                dy2Var = dy2Var2;
                if (objectVolatile instanceof br6) {
                    ((br6) objectVolatile).b();
                    break;
                } else if (objectVolatile == dy2Var) {
                    break;
                } else {
                    br6 br6Var = new br6(8, true);
                    br6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, br6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    dy2Var2 = dy2Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    dy2Var = dy2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, dy2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        dy2Var2 = dy2Var;
                    }
                }
                dy2Var2 = dy2Var;
            }
        }
        do {
        } while (l() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            yb4 yb4Var = (yb4) cz.a.getObjectVolatile(this, h);
            if (yb4Var != null) {
                synchronized (yb4Var) {
                    if (yb4Var.b() > 0) {
                        xb4Var = yb4Var.d(0);
                    } else {
                        xb4Var = null;
                    }
                }
                if (xb4Var != null) {
                    s(nanoTime, xb4Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void t(long j, xb4 xb4Var) {
        zb4 zb4Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = cz.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            zb4Var = this;
            c = 1;
        } else {
            yb4 yb4Var = (yb4) unsafe2.getObjectVolatile(this, j2);
            if (yb4Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = cz.a;
                    zb4Var = this;
                    if (unsafe.compareAndSwapObject(zb4Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(zb4Var, j2) != null) {
                        break;
                    }
                    this = zb4Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(zb4Var, j2);
                objectVolatile.getClass();
                yb4Var = (yb4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                zb4Var = this;
            }
            c = xb4Var.c(j, yb4Var, zb4Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    dld.b("unexpected result");
                    return;
                }
                return;
            }
            zb4Var.s(j, xb4Var);
            return;
        }
        yb4 yb4Var2 = (yb4) unsafe2.getObjectVolatile(zb4Var, j2);
        xb4 xb4Var2 = null;
        if (yb4Var2 != null) {
            synchronized (yb4Var2) {
                xb4[] xb4VarArr = yb4Var2.a;
                if (xb4VarArr != null) {
                    xb4Var2 = xb4VarArr[0];
                }
            }
        }
        if (xb4Var2 == xb4Var && Thread.currentThread() != (q = zb4Var.q())) {
            LockSupport.unpark(q);
        }
    }
}
