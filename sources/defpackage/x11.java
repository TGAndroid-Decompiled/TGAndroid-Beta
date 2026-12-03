package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class x11 implements yf1 {
    public static final long E;
    public static final long F;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(x11.class, "sendersAndCloseStatus$volatile");
    public static final AtomicLongFieldUpdater c;
    public static final AtomicLongFieldUpdater d;
    public static final AtomicLongFieldUpdater e;
    public static final AtomicReferenceFieldUpdater f;
    public static final long h;
    public static final long n;
    public static final long r;
    public static final long s;
    public static final long w;
    public static final long x;
    public static final long y;
    private volatile Object _closeCause$volatile;
    public final int a;
    private volatile long bufferEnd$volatile;
    private volatile Object bufferEndSegment$volatile;
    private volatile Object closeHandler$volatile;
    private volatile long completedExpandBuffersAndPauseFlag$volatile;
    private volatile Object receiveSegment$volatile;
    private volatile long receivers$volatile;
    private volatile Object sendSegment$volatile;
    private volatile long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = qx.a;
        F = unsafe.objectFieldOffset(x11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(x11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(x11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(x11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(x11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(x11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(x11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(x11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(x11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(x11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(x11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(x11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(x11.class.getDeclaredField("closeHandler$volatile"));
    }

    public x11(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            rk1 rk1Var = z11.a;
            if (i != 0) {
                if (i != Integer.MAX_VALUE) {
                    j = i;
                } else {
                    j = Long.MAX_VALUE;
                }
            } else {
                j = 0;
            }
            this.bufferEnd$volatile = j;
            this.completedExpandBuffersAndPauseFlag$volatile = j();
            rk1 rk1Var2 = new rk1(0L, null, this, 3);
            this.sendSegment$volatile = rk1Var2;
            this.receiveSegment$volatile = rk1Var2;
            if (v()) {
                rk1Var2 = z11.a;
                rk1Var2.getClass();
            }
            this.bufferEndSegment$volatile = rk1Var2;
            this._closeCause$volatile = z11.s;
            return;
        }
        bqa.h(ig4.n(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof tb1) {
            tb1 tb1Var = (tb1) obj;
            rk1 rk1Var = z11.a;
            hu5 b2 = tb1Var.b(ffc.a, null);
            if (b2 == null) {
                return false;
            }
            tb1Var.e(b2);
            return true;
        }
        u95.h(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof w11) {
            w11 w11Var = (w11) obj;
            vb1 vb1Var = w11Var.b;
            vb1Var.getClass();
            w11Var.b = null;
            w11Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            rk1 rk1Var = z11.a;
            hu5 b2 = vb1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            vb1Var.e(b2);
            return true;
        } else if (obj instanceof tb1) {
            tb1 tb1Var = (tb1) obj;
            rk1 rk1Var2 = z11.a;
            hu5 b3 = tb1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            tb1Var.e(b3);
            return true;
        } else {
            u95.h(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(rk1 rk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = rk1Var.h;
        Object l = rk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (qx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return z11.n;
                }
                if (rk1Var.k(i, l, obj)) {
                    g();
                    return z11.m;
                }
            }
        } else if (l == z11.d && rk1Var.k(i, l, z11.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            rk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = rk1Var.l(i);
            if (l2 != null && l2 != z11.e) {
                if (l2 == z11.d) {
                    if (rk1Var.k(i, l2, z11.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        rk1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    hu5 hu5Var = z11.j;
                    if (l2 == hu5Var) {
                        return z11.o;
                    }
                    if (l2 == z11.h) {
                        return z11.o;
                    }
                    if (l2 == z11.l) {
                        g();
                        return z11.o;
                    } else if (l2 != z11.g && rk1Var.k(i, l2, z11.f)) {
                        boolean z = l2 instanceof ruc;
                        if (z) {
                            l2 = ((ruc) l2).a;
                        }
                        if (B(l2)) {
                            rk1Var.o(i, z11.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            rk1Var.n(i, null);
                            return obj4;
                        }
                        rk1Var.o(i, hu5Var);
                        rk1Var.i();
                        if (z) {
                            g();
                        }
                        return z11.o;
                    }
                }
            } else if (j < (qx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (rk1Var.k(i, l2, z11.h)) {
                    g();
                    return z11.o;
                }
            } else if (obj == null) {
                return z11.n;
            } else {
                if (rk1Var.k(i, l2, obj)) {
                    g();
                    return z11.m;
                }
            }
        }
    }

    public final int D(rk1 rk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        rk1Var.n(i, obj);
        if (z) {
            return E(rk1Var, i, obj, j, obj2, z);
        }
        Object l = rk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (rk1Var.k(i, null, z11.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (rk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof quc) {
            rk1Var.n(i, null);
            if (A(l, obj)) {
                rk1Var.o(i, z11.i);
                return 0;
            }
            hu5 hu5Var = z11.k;
            if (rk1Var.h.getAndSet((i << 1) + 1, hu5Var) != hu5Var) {
                rk1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(rk1Var, i, obj, j, obj2, z);
    }

    public final int E(rk1 rk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = rk1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (rk1Var.k(i, null, z11.d)) {
                        break;
                    }
                } else if (z) {
                    if (rk1Var.k(i, null, z11.j)) {
                        rk1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (rk1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == z11.e) {
                if (rk1Var.k(i, l, z11.d)) {
                    break;
                }
            } else {
                hu5 hu5Var = z11.k;
                if (l == hu5Var) {
                    rk1Var.n(i, null);
                    return 5;
                } else if (l == z11.h) {
                    rk1Var.n(i, null);
                    return 5;
                } else if (l == z11.l) {
                    rk1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    rk1Var.n(i, null);
                    if (l instanceof ruc) {
                        l = ((ruc) l).a;
                    }
                    if (A(l, obj)) {
                        rk1Var.o(i, z11.i);
                        return 0;
                    }
                    if (rk1Var.h.getAndSet((i << 1) + 1, hu5Var) != hu5Var) {
                        rk1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        x11 x11Var = this;
        if (!x11Var.v()) {
            while (x11Var.j() <= j) {
                x11Var = this;
            }
            int i = z11.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = x11Var.j();
                    if (j3 != (qx.a.getLongVolatile(x11Var, j2) & 4611686018427387903L) || j3 != x11Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = qx.a;
                        long longVolatile = unsafe.getLongVolatile(x11Var, j2);
                        if (unsafe.compareAndSwapLong(x11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        x11Var = this;
                    }
                    while (true) {
                        long j4 = x11Var.j();
                        Unsafe unsafe2 = qx.a;
                        long longVolatile2 = unsafe2.getLongVolatile(x11Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == x11Var.j()) {
                            break;
                        } else if (!z) {
                            x11Var = this;
                            unsafe2.compareAndSwapLong(x11Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            x11Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = qx.a;
                        long longVolatile3 = unsafe3.getLongVolatile(x11Var, j2);
                        if (unsafe3.compareAndSwapLong(x11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        x11Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.wy2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x11.a(wy2, java.lang.Object):java.lang.Object");
    }

    public final boolean b(long j) {
        if (j >= j() && j >= m() + this.a) {
            return false;
        }
        return true;
    }

    public final boolean c(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        hu5 hu5Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        x11 x11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = qx.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(x11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                rk1 rk1Var = z11.a;
                if (unsafe4.compareAndSwapLong(x11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                x11Var = this;
            }
        }
        hu5 hu5Var2 = z11.s;
        while (true) {
            Unsafe unsafe5 = qx.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, hu5Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != hu5Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = qx.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = qx.a;
                j = F;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i != 0) {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                } else {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        t();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = qx.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    hu5Var = z11.q;
                } else {
                    hu5Var = z11.r;
                }
                hu5 hu5Var3 = hu5Var;
                do {
                    unsafe2 = qx.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, hu5Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                qdc.a(1, objectVolatile);
                ((lu4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override
    public Object d(Object obj) {
        boolean z;
        x11 x11Var = this;
        Unsafe unsafe = qx.a;
        long longVolatile = unsafe.getLongVolatile(x11Var, F);
        long j = 1152921504606846975L;
        if (x11Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !x11Var.b(longVolatile & 1152921504606846975L);
        }
        pk1 pk1Var = qk1.b;
        if (z) {
            return pk1Var;
        }
        hu5 hu5Var = z11.j;
        rk1 rk1Var = (rk1) unsafe.getObjectVolatile(x11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(x11Var);
            long j2 = andIncrement & j;
            boolean r2 = x11Var.r(andIncrement, false);
            int i = z11.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (rk1Var.d != j4) {
                rk1 i3 = x11Var.i(j4, rk1Var);
                if (i3 == null) {
                    if (r2) {
                        return new ok1(x11Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    rk1Var = i3;
                }
            }
            int D = x11Var.D(rk1Var, i2, obj, j2, hu5Var, r2);
            ffc ffcVar = ffc.a;
            if (D != 0) {
                if (D != 1) {
                    quc qucVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    rk1Var.b();
                                }
                                j = 1152921504606846975L;
                                x11Var = this;
                            } else {
                                if (j2 < m()) {
                                    rk1Var.b();
                                }
                                return new ok1(n());
                            }
                        } else {
                            jnb.g("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        rk1Var.i();
                        return new ok1(n());
                    } else {
                        if (hu5Var instanceof quc) {
                            qucVar = (quc) hu5Var;
                        }
                        if (qucVar != null) {
                            qucVar.a(rk1Var, i2 + i);
                        }
                        rk1Var.i();
                        return pk1Var;
                    }
                } else {
                    return ffcVar;
                }
            } else {
                rk1Var.b();
                return ffcVar;
            }
        }
    }

    public final defpackage.rk1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x11.e(long):rk1");
    }

    public final void f(long j) {
        rk1 rk1Var = (rk1) qx.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = qx.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            x11 x11Var = this;
            if (unsafe.compareAndSwapLong(x11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = z11.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (rk1Var.d != j4) {
                    rk1 h2 = x11Var.h(j4, rk1Var);
                    if (h2 != null) {
                        rk1Var = h2;
                    }
                }
                rk1 rk1Var2 = rk1Var;
                if (x11Var.C(rk1Var2, i, longVolatile, null) == z11.o) {
                    if (longVolatile < x11Var.o()) {
                        rk1Var2.b();
                    }
                } else {
                    rk1Var2.b();
                }
                this = x11Var;
                rk1Var = rk1Var2;
            }
            this = x11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = qx.a;
        long j = r;
        rk1 rk1Var = (rk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / z11.b;
            if (o() <= andIncrement) {
                if (rk1Var.d < j2 && rk1Var.c() != null) {
                    w(j2, rk1Var);
                }
                p(1L);
                return;
            }
            if (rk1Var.d != j2) {
                y11 y11Var = y11.a;
                while (true) {
                    b2 = tf3.b(rk1Var, j2, y11Var);
                    if (g5f.b(b2)) {
                        break;
                    }
                    r4a a = g5f.a(b2);
                    while (true) {
                        r4a r4aVar = (r4a) qx.a.getObjectVolatile(this, j);
                        if (r4aVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = qx.a;
                                if (unsafe.compareAndSwapObject(this, r, r4aVar, a)) {
                                    if (r4aVar.f()) {
                                        r4aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == r4aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                rk1 rk1Var2 = null;
                if (g5f.b(b2)) {
                    t();
                    w(j2, rk1Var);
                    p(1L);
                } else {
                    rk1 rk1Var3 = (rk1) g5f.a(b2);
                    long j3 = rk1Var3.d;
                    if (j3 > j2) {
                        long j4 = z11.b * j3;
                        if (!qx.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        rk1Var2 = rk1Var3;
                    }
                }
                if (rk1Var2 != null) {
                    rk1Var = rk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % z11.b);
            Object l = rk1Var.l(i);
            boolean z = l instanceof quc;
            long j5 = y;
            if (!z || andIncrement < qx.a.getLongVolatile(this, j5) || !rk1Var.k(i, l, z11.g)) {
                while (true) {
                    Object l2 = rk1Var.l(i);
                    if (l2 instanceof quc) {
                        if (andIncrement < qx.a.getLongVolatile(this, j5)) {
                            if (rk1Var.k(i, l2, new ruc((quc) l2))) {
                                break loop0;
                            }
                        } else if (rk1Var.k(i, l2, z11.g)) {
                            if (B(l2)) {
                                rk1Var.o(i, z11.d);
                                break;
                            } else {
                                rk1Var.o(i, z11.j);
                                rk1Var.i();
                            }
                        }
                    } else if (l2 != z11.j) {
                        if (l2 == null) {
                            if (rk1Var.k(i, l2, z11.e)) {
                                break loop0;
                            }
                        } else if (l2 == z11.d || l2 == z11.h || l2 == z11.i || l2 == z11.k || l2 == z11.l) {
                            break loop0;
                        } else if (l2 != z11.f) {
                            u95.h(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                rk1Var.o(i, z11.d);
                break;
            } else {
                rk1Var.o(i, z11.j);
                rk1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.rk1 h(long r16, defpackage.rk1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x11.h(long, rk1):rk1");
    }

    public final rk1 i(long j, rk1 rk1Var) {
        Object b2;
        rk1 rk1Var2;
        long j2;
        Unsafe unsafe;
        x11 x11Var = this;
        rk1 rk1Var3 = z11.a;
        y11 y11Var = y11.a;
        loop0: while (true) {
            b2 = tf3.b(rk1Var, j, y11Var);
            if (g5f.b(b2)) {
                break;
            }
            r4a a = g5f.a(b2);
            while (true) {
                Unsafe unsafe2 = qx.a;
                long j3 = E;
                r4a r4aVar = (r4a) unsafe2.getObjectVolatile(x11Var, j3);
                if (r4aVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = qx.a;
                        if (unsafe.compareAndSwapObject(x11Var, E, r4aVar, a)) {
                            if (r4aVar.f()) {
                                r4aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(x11Var, j3) == r4aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        rk1 rk1Var4 = null;
        if (g5f.b(b2)) {
            x11Var.t();
            if (rk1Var.d * z11.b >= x11Var.m()) {
                return null;
            }
            rk1Var.b();
            return null;
        }
        rk1 rk1Var5 = (rk1) g5f.a(b2);
        long j4 = rk1Var5.d;
        if (j4 > j) {
            long j5 = j4 * z11.b;
            while (true) {
                Unsafe unsafe3 = qx.a;
                long j6 = F;
                long longVolatile = unsafe3.getLongVolatile(x11Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    rk1Var2 = rk1Var4;
                    j2 = j4;
                    break;
                }
                rk1Var2 = rk1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(x11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                x11Var = this;
                rk1Var4 = rk1Var2;
                j4 = j2;
            }
            if (j2 * z11.b < m()) {
                rk1Var5.b();
                return rk1Var2;
            }
            return rk1Var2;
        }
        return rk1Var5;
    }

    public final long j() {
        return qx.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) qx.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return qx.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return qx.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((qx.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x11.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(qx.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(qx.a.getLongVolatile(this, F), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x11.toString():java.lang.String");
    }

    public boolean u() {
        return false;
    }

    public final boolean v() {
        long j = j();
        if (j != 0 && j != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    public final void w(long r7, defpackage.rk1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x11.w(long, rk1):void");
    }

    public final Object x(wy2 wy2Var, Object obj) {
        vb1 vb1Var = new vb1(1, qwe.a(wy2Var));
        vb1Var.s();
        vb1Var.resumeWith(new qj9(n()));
        Object q = vb1Var.q();
        if (q == sz2.a) {
            return q;
        }
        return ffc.a;
    }

    public final void y(Object obj, vb1 vb1Var) {
        vb1Var.resumeWith(new qj9(n()));
    }

    public final void z(quc qucVar, boolean z) {
        Throwable n2;
        if (qucVar instanceof tb1) {
            wy2 wy2Var = (wy2) qucVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            wy2Var.resumeWith(new qj9(n2));
        } else if (qucVar instanceof w11) {
            w11 w11Var = (w11) qucVar;
            vb1 vb1Var = w11Var.b;
            vb1Var.getClass();
            w11Var.b = null;
            w11Var.a = z11.l;
            Throwable k = w11Var.c.k();
            if (k == null) {
                vb1Var.resumeWith(Boolean.FALSE);
            } else {
                vb1Var.resumeWith(new qj9(k));
            }
        } else {
            u95.h(qucVar, "Unexpected waiter: ");
        }
    }
}
