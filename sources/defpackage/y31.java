package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class y31 implements ai1 {
    public static final long H;
    public static final long I;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(y31.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ez.a;
        I = unsafe.objectFieldOffset(y31.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(y31.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(y31.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(y31.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(y31.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(y31.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(y31.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(y31.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(y31.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(y31.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(y31.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(y31.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(y31.class.getDeclaredField("closeHandler$volatile"));
    }

    public y31(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            um1 um1Var = a41.a;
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
            um1 um1Var2 = new um1(0L, null, this, 3);
            this.sendSegment$volatile = um1Var2;
            this.receiveSegment$volatile = um1Var2;
            if (v()) {
                um1Var2 = a41.a;
                um1Var2.getClass();
            }
            this.bufferEndSegment$volatile = um1Var2;
            this._closeCause$volatile = a41.s;
            return;
        }
        wfa.n(pl4.p(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof vd1) {
            vd1 vd1Var = (vd1) obj;
            um1 um1Var = a41.a;
            a36 b2 = vd1Var.b(etc.a, null);
            if (b2 == null) {
                return false;
            }
            vd1Var.e(b2);
            return true;
        }
        bf5.j(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof x31) {
            x31 x31Var = (x31) obj;
            xd1 xd1Var = x31Var.b;
            xd1Var.getClass();
            x31Var.b = null;
            x31Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            um1 um1Var = a41.a;
            a36 b2 = xd1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            xd1Var.e(b2);
            return true;
        } else if (obj instanceof vd1) {
            vd1 vd1Var = (vd1) obj;
            um1 um1Var2 = a41.a;
            a36 b3 = vd1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            vd1Var.e(b3);
            return true;
        } else {
            bf5.j(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(um1 um1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = um1Var.h;
        Object l = um1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ez.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return a41.n;
                }
                if (um1Var.k(i, l, obj)) {
                    g();
                    return a41.m;
                }
            }
        } else if (l == a41.d && um1Var.k(i, l, a41.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            um1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = um1Var.l(i);
            if (l2 != null && l2 != a41.e) {
                if (l2 == a41.d) {
                    if (um1Var.k(i, l2, a41.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        um1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    a36 a36Var = a41.j;
                    if (l2 == a36Var) {
                        return a41.o;
                    }
                    if (l2 == a41.h) {
                        return a41.o;
                    }
                    if (l2 == a41.l) {
                        g();
                        return a41.o;
                    } else if (l2 != a41.g && um1Var.k(i, l2, a41.f)) {
                        boolean z = l2 instanceof qad;
                        if (z) {
                            l2 = ((qad) l2).a;
                        }
                        if (B(l2)) {
                            um1Var.o(i, a41.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            um1Var.n(i, null);
                            return obj4;
                        }
                        um1Var.o(i, a36Var);
                        um1Var.i();
                        if (z) {
                            g();
                        }
                        return a41.o;
                    }
                }
            } else if (j < (ez.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (um1Var.k(i, l2, a41.h)) {
                    g();
                    return a41.o;
                }
            } else if (obj == null) {
                return a41.n;
            } else {
                if (um1Var.k(i, l2, obj)) {
                    g();
                    return a41.m;
                }
            }
        }
    }

    public final int D(um1 um1Var, int i, Object obj, long j, Object obj2, boolean z) {
        um1Var.n(i, obj);
        if (z) {
            return E(um1Var, i, obj, j, obj2, z);
        }
        Object l = um1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (um1Var.k(i, null, a41.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (um1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof pad) {
            um1Var.n(i, null);
            if (A(l, obj)) {
                um1Var.o(i, a41.i);
                return 0;
            }
            a36 a36Var = a41.k;
            if (um1Var.h.getAndSet((i << 1) + 1, a36Var) != a36Var) {
                um1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(um1Var, i, obj, j, obj2, z);
    }

    public final int E(um1 um1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = um1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (um1Var.k(i, null, a41.d)) {
                        break;
                    }
                } else if (z) {
                    if (um1Var.k(i, null, a41.j)) {
                        um1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (um1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == a41.e) {
                if (um1Var.k(i, l, a41.d)) {
                    break;
                }
            } else {
                a36 a36Var = a41.k;
                if (l == a36Var) {
                    um1Var.n(i, null);
                    return 5;
                } else if (l == a41.h) {
                    um1Var.n(i, null);
                    return 5;
                } else if (l == a41.l) {
                    um1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    um1Var.n(i, null);
                    if (l instanceof qad) {
                        l = ((qad) l).a;
                    }
                    if (A(l, obj)) {
                        um1Var.o(i, a41.i);
                        return 0;
                    }
                    if (um1Var.h.getAndSet((i << 1) + 1, a36Var) != a36Var) {
                        um1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        y31 y31Var = this;
        if (!y31Var.v()) {
            while (y31Var.j() <= j) {
                y31Var = this;
            }
            int i = a41.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = y31Var.j();
                    if (j3 != (ez.a.getLongVolatile(y31Var, j2) & 4611686018427387903L) || j3 != y31Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long longVolatile = unsafe.getLongVolatile(y31Var, j2);
                        if (unsafe.compareAndSwapLong(y31Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        y31Var = this;
                    }
                    while (true) {
                        long j4 = y31Var.j();
                        Unsafe unsafe2 = ez.a;
                        long longVolatile2 = unsafe2.getLongVolatile(y31Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == y31Var.j()) {
                            break;
                        } else if (!z) {
                            y31Var = this;
                            unsafe2.compareAndSwapLong(y31Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            y31Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = ez.a;
                        long longVolatile3 = unsafe3.getLongVolatile(y31Var, j2);
                        if (unsafe3.compareAndSwapLong(y31Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        y31Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.v13 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y31.a(v13, java.lang.Object):java.lang.Object");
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
        a36 a36Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        y31 y31Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ez.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(y31Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                um1 um1Var = a41.a;
                if (unsafe4.compareAndSwapLong(y31Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                y31Var = this;
            }
        }
        a36 a36Var2 = a41.s;
        while (true) {
            Unsafe unsafe5 = ez.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, a36Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != a36Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ez.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ez.a;
                j = I;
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
                Unsafe unsafe6 = ez.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    a36Var = a41.q;
                } else {
                    a36Var = a41.r;
                }
                a36 a36Var3 = a36Var;
                do {
                    unsafe2 = ez.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, a36Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                nrc.a(1, objectVolatile);
                ((a15) objectVolatile).invoke(k());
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
        y31 y31Var = this;
        Unsafe unsafe = ez.a;
        long longVolatile = unsafe.getLongVolatile(y31Var, I);
        long j = 1152921504606846975L;
        if (y31Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !y31Var.b(longVolatile & 1152921504606846975L);
        }
        sm1 sm1Var = tm1.b;
        if (z) {
            return sm1Var;
        }
        a36 a36Var = a41.j;
        um1 um1Var = (um1) unsafe.getObjectVolatile(y31Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(y31Var);
            long j2 = andIncrement & j;
            boolean r2 = y31Var.r(andIncrement, false);
            int i = a41.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (um1Var.d != j4) {
                um1 i3 = y31Var.i(j4, um1Var);
                if (i3 == null) {
                    if (r2) {
                        return new rm1(y31Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    um1Var = i3;
                }
            }
            int D = y31Var.D(um1Var, i2, obj, j2, a36Var, r2);
            etc etcVar = etc.a;
            if (D != 0) {
                if (D != 1) {
                    pad padVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    um1Var.b();
                                }
                                j = 1152921504606846975L;
                                y31Var = this;
                            } else {
                                if (j2 < m()) {
                                    um1Var.b();
                                }
                                return new rm1(n());
                            }
                        } else {
                            qac.g("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        um1Var.i();
                        return new rm1(n());
                    } else {
                        if (a36Var instanceof pad) {
                            padVar = (pad) a36Var;
                        }
                        if (padVar != null) {
                            padVar.a(um1Var, i2 + i);
                        }
                        um1Var.i();
                        return sm1Var;
                    }
                } else {
                    return etcVar;
                }
            } else {
                um1Var.b();
                return etcVar;
            }
        }
    }

    public final defpackage.um1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y31.e(long):um1");
    }

    public final void f(long j) {
        um1 um1Var = (um1) ez.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ez.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            y31 y31Var = this;
            if (unsafe.compareAndSwapLong(y31Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = a41.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (um1Var.d != j4) {
                    um1 h2 = y31Var.h(j4, um1Var);
                    if (h2 != null) {
                        um1Var = h2;
                    }
                }
                um1 um1Var2 = um1Var;
                if (y31Var.C(um1Var2, i, longVolatile, null) == a41.o) {
                    if (longVolatile < y31Var.o()) {
                        um1Var2.b();
                    }
                } else {
                    um1Var2.b();
                }
                this = y31Var;
                um1Var = um1Var2;
            }
            this = y31Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ez.a;
        long j = r;
        um1 um1Var = (um1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / a41.b;
            if (o() <= andIncrement) {
                if (um1Var.d < j2 && um1Var.c() != null) {
                    w(j2, um1Var);
                }
                p(1L);
                return;
            }
            if (um1Var.d != j2) {
                z31 z31Var = z31.a;
                while (true) {
                    b2 = gk3.b(um1Var, j2, z31Var);
                    if (ulf.b(b2)) {
                        break;
                    }
                    rga a = ulf.a(b2);
                    while (true) {
                        rga rgaVar = (rga) ez.a.getObjectVolatile(this, j);
                        if (rgaVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = ez.a;
                                if (unsafe.compareAndSwapObject(this, r, rgaVar, a)) {
                                    if (rgaVar.f()) {
                                        rgaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == rgaVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                um1 um1Var2 = null;
                if (ulf.b(b2)) {
                    t();
                    w(j2, um1Var);
                    p(1L);
                } else {
                    um1 um1Var3 = (um1) ulf.a(b2);
                    long j3 = um1Var3.d;
                    if (j3 > j2) {
                        long j4 = a41.b * j3;
                        if (!ez.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        um1Var2 = um1Var3;
                    }
                }
                if (um1Var2 != null) {
                    um1Var = um1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % a41.b);
            Object l = um1Var.l(i);
            boolean z = l instanceof pad;
            long j5 = y;
            if (!z || andIncrement < ez.a.getLongVolatile(this, j5) || !um1Var.k(i, l, a41.g)) {
                while (true) {
                    Object l2 = um1Var.l(i);
                    if (l2 instanceof pad) {
                        if (andIncrement < ez.a.getLongVolatile(this, j5)) {
                            if (um1Var.k(i, l2, new qad((pad) l2))) {
                                break loop0;
                            }
                        } else if (um1Var.k(i, l2, a41.g)) {
                            if (B(l2)) {
                                um1Var.o(i, a41.d);
                                break;
                            } else {
                                um1Var.o(i, a41.j);
                                um1Var.i();
                            }
                        }
                    } else if (l2 != a41.j) {
                        if (l2 == null) {
                            if (um1Var.k(i, l2, a41.e)) {
                                break loop0;
                            }
                        } else if (l2 == a41.d || l2 == a41.h || l2 == a41.i || l2 == a41.k || l2 == a41.l) {
                            break loop0;
                        } else if (l2 != a41.f) {
                            bf5.j(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                um1Var.o(i, a41.d);
                break;
            } else {
                um1Var.o(i, a41.j);
                um1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.um1 h(long r16, defpackage.um1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y31.h(long, um1):um1");
    }

    public final um1 i(long j, um1 um1Var) {
        Object b2;
        um1 um1Var2;
        long j2;
        Unsafe unsafe;
        y31 y31Var = this;
        um1 um1Var3 = a41.a;
        z31 z31Var = z31.a;
        loop0: while (true) {
            b2 = gk3.b(um1Var, j, z31Var);
            if (ulf.b(b2)) {
                break;
            }
            rga a = ulf.a(b2);
            while (true) {
                Unsafe unsafe2 = ez.a;
                long j3 = H;
                rga rgaVar = (rga) unsafe2.getObjectVolatile(y31Var, j3);
                if (rgaVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(y31Var, H, rgaVar, a)) {
                            if (rgaVar.f()) {
                                rgaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(y31Var, j3) == rgaVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        um1 um1Var4 = null;
        if (ulf.b(b2)) {
            y31Var.t();
            if (um1Var.d * a41.b >= y31Var.m()) {
                return null;
            }
            um1Var.b();
            return null;
        }
        um1 um1Var5 = (um1) ulf.a(b2);
        long j4 = um1Var5.d;
        if (j4 > j) {
            long j5 = j4 * a41.b;
            while (true) {
                Unsafe unsafe3 = ez.a;
                long j6 = I;
                long longVolatile = unsafe3.getLongVolatile(y31Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    um1Var2 = um1Var4;
                    j2 = j4;
                    break;
                }
                um1Var2 = um1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(y31Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                y31Var = this;
                um1Var4 = um1Var2;
                j4 = j2;
            }
            if (j2 * a41.b < m()) {
                um1Var5.b();
                return um1Var2;
            }
            return um1Var2;
        }
        return um1Var5;
    }

    public final long j() {
        return ez.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ez.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return ez.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return ez.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((ez.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y31.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(ez.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(ez.a.getLongVolatile(this, I), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y31.toString():java.lang.String");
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

    public final void w(long r7, defpackage.um1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y31.w(long, um1):void");
    }

    public final Object x(v13 v13Var, Object obj) {
        xd1 xd1Var = new xd1(1, fdf.a(v13Var));
        xd1Var.s();
        xd1Var.resumeWith(new tu9(n()));
        Object q = xd1Var.q();
        if (q == r23.a) {
            return q;
        }
        return etc.a;
    }

    public final void y(Object obj, xd1 xd1Var) {
        xd1Var.resumeWith(new tu9(n()));
    }

    public final void z(pad padVar, boolean z) {
        Throwable n2;
        if (padVar instanceof vd1) {
            v13 v13Var = (v13) padVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            v13Var.resumeWith(new tu9(n2));
        } else if (padVar instanceof x31) {
            x31 x31Var = (x31) padVar;
            xd1 xd1Var = x31Var.b;
            xd1Var.getClass();
            x31Var.b = null;
            x31Var.a = a41.l;
            Throwable k = x31Var.c.k();
            if (k == null) {
                xd1Var.resumeWith(Boolean.FALSE);
            } else {
                xd1Var.resumeWith(new tu9(k));
            }
        } else {
            bf5.j(padVar, "Unexpected waiter: ");
        }
    }
}
