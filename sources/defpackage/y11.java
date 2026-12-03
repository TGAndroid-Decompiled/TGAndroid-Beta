package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class y11 implements zf1 {
    public static final long E;
    public static final long F;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(y11.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = rx.a;
        F = unsafe.objectFieldOffset(y11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(y11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(y11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(y11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(y11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(y11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(y11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(y11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(y11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(y11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(y11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(y11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(y11.class.getDeclaredField("closeHandler$volatile"));
    }

    public y11(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            sk1 sk1Var = a21.a;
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
            sk1 sk1Var2 = new sk1(0L, null, this, 3);
            this.sendSegment$volatile = sk1Var2;
            this.receiveSegment$volatile = sk1Var2;
            if (v()) {
                sk1Var2 = a21.a;
                sk1Var2.getClass();
            }
            this.bufferEndSegment$volatile = sk1Var2;
            this._closeCause$volatile = a21.s;
            return;
        }
        cqa.h(en4.n(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof ub1) {
            ub1 ub1Var = (ub1) obj;
            sk1 sk1Var = a21.a;
            ju5 b2 = ub1Var.b(gfc.a, null);
            if (b2 == null) {
                return false;
            }
            ub1Var.e(b2);
            return true;
        }
        w95.i(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof x11) {
            x11 x11Var = (x11) obj;
            wb1 wb1Var = x11Var.b;
            wb1Var.getClass();
            x11Var.b = null;
            x11Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            sk1 sk1Var = a21.a;
            ju5 b2 = wb1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            wb1Var.e(b2);
            return true;
        } else if (obj instanceof ub1) {
            ub1 ub1Var = (ub1) obj;
            sk1 sk1Var2 = a21.a;
            ju5 b3 = ub1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            ub1Var.e(b3);
            return true;
        } else {
            w95.i(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(sk1 sk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = sk1Var.h;
        Object l = sk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (rx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return a21.n;
                }
                if (sk1Var.k(i, l, obj)) {
                    g();
                    return a21.m;
                }
            }
        } else if (l == a21.d && sk1Var.k(i, l, a21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            sk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = sk1Var.l(i);
            if (l2 != null && l2 != a21.e) {
                if (l2 == a21.d) {
                    if (sk1Var.k(i, l2, a21.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        sk1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    ju5 ju5Var = a21.j;
                    if (l2 == ju5Var) {
                        return a21.o;
                    }
                    if (l2 == a21.h) {
                        return a21.o;
                    }
                    if (l2 == a21.l) {
                        g();
                        return a21.o;
                    } else if (l2 != a21.g && sk1Var.k(i, l2, a21.f)) {
                        boolean z = l2 instanceof suc;
                        if (z) {
                            l2 = ((suc) l2).a;
                        }
                        if (B(l2)) {
                            sk1Var.o(i, a21.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            sk1Var.n(i, null);
                            return obj4;
                        }
                        sk1Var.o(i, ju5Var);
                        sk1Var.i();
                        if (z) {
                            g();
                        }
                        return a21.o;
                    }
                }
            } else if (j < (rx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (sk1Var.k(i, l2, a21.h)) {
                    g();
                    return a21.o;
                }
            } else if (obj == null) {
                return a21.n;
            } else {
                if (sk1Var.k(i, l2, obj)) {
                    g();
                    return a21.m;
                }
            }
        }
    }

    public final int D(sk1 sk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        sk1Var.n(i, obj);
        if (z) {
            return E(sk1Var, i, obj, j, obj2, z);
        }
        Object l = sk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (sk1Var.k(i, null, a21.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (sk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof ruc) {
            sk1Var.n(i, null);
            if (A(l, obj)) {
                sk1Var.o(i, a21.i);
                return 0;
            }
            ju5 ju5Var = a21.k;
            if (sk1Var.h.getAndSet((i << 1) + 1, ju5Var) != ju5Var) {
                sk1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(sk1Var, i, obj, j, obj2, z);
    }

    public final int E(sk1 sk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = sk1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (sk1Var.k(i, null, a21.d)) {
                        break;
                    }
                } else if (z) {
                    if (sk1Var.k(i, null, a21.j)) {
                        sk1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (sk1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == a21.e) {
                if (sk1Var.k(i, l, a21.d)) {
                    break;
                }
            } else {
                ju5 ju5Var = a21.k;
                if (l == ju5Var) {
                    sk1Var.n(i, null);
                    return 5;
                } else if (l == a21.h) {
                    sk1Var.n(i, null);
                    return 5;
                } else if (l == a21.l) {
                    sk1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    sk1Var.n(i, null);
                    if (l instanceof suc) {
                        l = ((suc) l).a;
                    }
                    if (A(l, obj)) {
                        sk1Var.o(i, a21.i);
                        return 0;
                    }
                    if (sk1Var.h.getAndSet((i << 1) + 1, ju5Var) != ju5Var) {
                        sk1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        y11 y11Var = this;
        if (!y11Var.v()) {
            while (y11Var.j() <= j) {
                y11Var = this;
            }
            int i = a21.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = y11Var.j();
                    if (j3 != (rx.a.getLongVolatile(y11Var, j2) & 4611686018427387903L) || j3 != y11Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long longVolatile = unsafe.getLongVolatile(y11Var, j2);
                        if (unsafe.compareAndSwapLong(y11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        y11Var = this;
                    }
                    while (true) {
                        long j4 = y11Var.j();
                        Unsafe unsafe2 = rx.a;
                        long longVolatile2 = unsafe2.getLongVolatile(y11Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == y11Var.j()) {
                            break;
                        } else if (!z) {
                            y11Var = this;
                            unsafe2.compareAndSwapLong(y11Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            y11Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = rx.a;
                        long longVolatile3 = unsafe3.getLongVolatile(y11Var, j2);
                        if (unsafe3.compareAndSwapLong(y11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        y11Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.xy2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y11.a(xy2, java.lang.Object):java.lang.Object");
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
        ju5 ju5Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        y11 y11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = rx.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(y11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                sk1 sk1Var = a21.a;
                if (unsafe4.compareAndSwapLong(y11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                y11Var = this;
            }
        }
        ju5 ju5Var2 = a21.s;
        while (true) {
            Unsafe unsafe5 = rx.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, ju5Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != ju5Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = rx.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = rx.a;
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
                Unsafe unsafe6 = rx.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    ju5Var = a21.q;
                } else {
                    ju5Var = a21.r;
                }
                ju5 ju5Var3 = ju5Var;
                do {
                    unsafe2 = rx.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, ju5Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                rdc.a(1, objectVolatile);
                ((nu4) objectVolatile).invoke(k());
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
        y11 y11Var = this;
        Unsafe unsafe = rx.a;
        long longVolatile = unsafe.getLongVolatile(y11Var, F);
        long j = 1152921504606846975L;
        if (y11Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !y11Var.b(longVolatile & 1152921504606846975L);
        }
        qk1 qk1Var = rk1.b;
        if (z) {
            return qk1Var;
        }
        ju5 ju5Var = a21.j;
        sk1 sk1Var = (sk1) unsafe.getObjectVolatile(y11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(y11Var);
            long j2 = andIncrement & j;
            boolean r2 = y11Var.r(andIncrement, false);
            int i = a21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (sk1Var.d != j4) {
                sk1 i3 = y11Var.i(j4, sk1Var);
                if (i3 == null) {
                    if (r2) {
                        return new pk1(y11Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    sk1Var = i3;
                }
            }
            int D = y11Var.D(sk1Var, i2, obj, j2, ju5Var, r2);
            gfc gfcVar = gfc.a;
            if (D != 0) {
                if (D != 1) {
                    ruc rucVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    sk1Var.b();
                                }
                                j = 1152921504606846975L;
                                y11Var = this;
                            } else {
                                if (j2 < m()) {
                                    sk1Var.b();
                                }
                                return new pk1(n());
                            }
                        } else {
                            knb.g("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        sk1Var.i();
                        return new pk1(n());
                    } else {
                        if (ju5Var instanceof ruc) {
                            rucVar = (ruc) ju5Var;
                        }
                        if (rucVar != null) {
                            rucVar.a(sk1Var, i2 + i);
                        }
                        sk1Var.i();
                        return qk1Var;
                    }
                } else {
                    return gfcVar;
                }
            } else {
                sk1Var.b();
                return gfcVar;
            }
        }
    }

    public final defpackage.sk1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y11.e(long):sk1");
    }

    public final void f(long j) {
        sk1 sk1Var = (sk1) rx.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = rx.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            y11 y11Var = this;
            if (unsafe.compareAndSwapLong(y11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = a21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (sk1Var.d != j4) {
                    sk1 h2 = y11Var.h(j4, sk1Var);
                    if (h2 != null) {
                        sk1Var = h2;
                    }
                }
                sk1 sk1Var2 = sk1Var;
                if (y11Var.C(sk1Var2, i, longVolatile, null) == a21.o) {
                    if (longVolatile < y11Var.o()) {
                        sk1Var2.b();
                    }
                } else {
                    sk1Var2.b();
                }
                this = y11Var;
                sk1Var = sk1Var2;
            }
            this = y11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = rx.a;
        long j = r;
        sk1 sk1Var = (sk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / a21.b;
            if (o() <= andIncrement) {
                if (sk1Var.d < j2 && sk1Var.c() != null) {
                    w(j2, sk1Var);
                }
                p(1L);
                return;
            }
            if (sk1Var.d != j2) {
                z11 z11Var = z11.a;
                while (true) {
                    b2 = uf3.b(sk1Var, j2, z11Var);
                    if (g5f.b(b2)) {
                        break;
                    }
                    s4a a = g5f.a(b2);
                    while (true) {
                        s4a s4aVar = (s4a) rx.a.getObjectVolatile(this, j);
                        if (s4aVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = rx.a;
                                if (unsafe.compareAndSwapObject(this, r, s4aVar, a)) {
                                    if (s4aVar.f()) {
                                        s4aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == s4aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                sk1 sk1Var2 = null;
                if (g5f.b(b2)) {
                    t();
                    w(j2, sk1Var);
                    p(1L);
                } else {
                    sk1 sk1Var3 = (sk1) g5f.a(b2);
                    long j3 = sk1Var3.d;
                    if (j3 > j2) {
                        long j4 = a21.b * j3;
                        if (!rx.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        sk1Var2 = sk1Var3;
                    }
                }
                if (sk1Var2 != null) {
                    sk1Var = sk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % a21.b);
            Object l = sk1Var.l(i);
            boolean z = l instanceof ruc;
            long j5 = y;
            if (!z || andIncrement < rx.a.getLongVolatile(this, j5) || !sk1Var.k(i, l, a21.g)) {
                while (true) {
                    Object l2 = sk1Var.l(i);
                    if (l2 instanceof ruc) {
                        if (andIncrement < rx.a.getLongVolatile(this, j5)) {
                            if (sk1Var.k(i, l2, new suc((ruc) l2))) {
                                break loop0;
                            }
                        } else if (sk1Var.k(i, l2, a21.g)) {
                            if (B(l2)) {
                                sk1Var.o(i, a21.d);
                                break;
                            } else {
                                sk1Var.o(i, a21.j);
                                sk1Var.i();
                            }
                        }
                    } else if (l2 != a21.j) {
                        if (l2 == null) {
                            if (sk1Var.k(i, l2, a21.e)) {
                                break loop0;
                            }
                        } else if (l2 == a21.d || l2 == a21.h || l2 == a21.i || l2 == a21.k || l2 == a21.l) {
                            break loop0;
                        } else if (l2 != a21.f) {
                            w95.i(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                sk1Var.o(i, a21.d);
                break;
            } else {
                sk1Var.o(i, a21.j);
                sk1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.sk1 h(long r16, defpackage.sk1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y11.h(long, sk1):sk1");
    }

    public final sk1 i(long j, sk1 sk1Var) {
        Object b2;
        sk1 sk1Var2;
        long j2;
        Unsafe unsafe;
        y11 y11Var = this;
        sk1 sk1Var3 = a21.a;
        z11 z11Var = z11.a;
        loop0: while (true) {
            b2 = uf3.b(sk1Var, j, z11Var);
            if (g5f.b(b2)) {
                break;
            }
            s4a a = g5f.a(b2);
            while (true) {
                Unsafe unsafe2 = rx.a;
                long j3 = E;
                s4a s4aVar = (s4a) unsafe2.getObjectVolatile(y11Var, j3);
                if (s4aVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = rx.a;
                        if (unsafe.compareAndSwapObject(y11Var, E, s4aVar, a)) {
                            if (s4aVar.f()) {
                                s4aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(y11Var, j3) == s4aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        sk1 sk1Var4 = null;
        if (g5f.b(b2)) {
            y11Var.t();
            if (sk1Var.d * a21.b >= y11Var.m()) {
                return null;
            }
            sk1Var.b();
            return null;
        }
        sk1 sk1Var5 = (sk1) g5f.a(b2);
        long j4 = sk1Var5.d;
        if (j4 > j) {
            long j5 = j4 * a21.b;
            while (true) {
                Unsafe unsafe3 = rx.a;
                long j6 = F;
                long longVolatile = unsafe3.getLongVolatile(y11Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    sk1Var2 = sk1Var4;
                    j2 = j4;
                    break;
                }
                sk1Var2 = sk1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(y11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                y11Var = this;
                sk1Var4 = sk1Var2;
                j4 = j2;
            }
            if (j2 * a21.b < m()) {
                sk1Var5.b();
                return sk1Var2;
            }
            return sk1Var2;
        }
        return sk1Var5;
    }

    public final long j() {
        return rx.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) rx.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return rx.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return rx.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((rx.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y11.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(rx.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(rx.a.getLongVolatile(this, F), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y11.toString():java.lang.String");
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

    public final void w(long r7, defpackage.sk1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y11.w(long, sk1):void");
    }

    public final Object x(xy2 xy2Var, Object obj) {
        wb1 wb1Var = new wb1(1, qwe.a(xy2Var));
        wb1Var.s();
        wb1Var.resumeWith(new rj9(n()));
        Object q = wb1Var.q();
        if (q == tz2.a) {
            return q;
        }
        return gfc.a;
    }

    public final void y(Object obj, wb1 wb1Var) {
        wb1Var.resumeWith(new rj9(n()));
    }

    public final void z(ruc rucVar, boolean z) {
        Throwable n2;
        if (rucVar instanceof ub1) {
            xy2 xy2Var = (xy2) rucVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            xy2Var.resumeWith(new rj9(n2));
        } else if (rucVar instanceof x11) {
            x11 x11Var = (x11) rucVar;
            wb1 wb1Var = x11Var.b;
            wb1Var.getClass();
            x11Var.b = null;
            x11Var.a = a21.l;
            Throwable k = x11Var.c.k();
            if (k == null) {
                wb1Var.resumeWith(Boolean.FALSE);
            } else {
                wb1Var.resumeWith(new rj9(k));
            }
        } else {
            w95.i(rucVar, "Unexpected waiter: ");
        }
    }
}
