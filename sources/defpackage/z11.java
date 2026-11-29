package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class z11 implements xf1 {
    public static final long E;
    public static final long F;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(z11.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = fy.a;
        F = unsafe.objectFieldOffset(z11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(z11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(z11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(z11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(z11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(z11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(z11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(z11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(z11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(z11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(z11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(z11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(z11.class.getDeclaredField("closeHandler$volatile"));
    }

    public z11(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            qk1 qk1Var = b21.a;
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
            qk1 qk1Var2 = new qk1(0L, null, this, 3);
            this.sendSegment$volatile = qk1Var2;
            this.receiveSegment$volatile = qk1Var2;
            if (v()) {
                qk1Var2 = b21.a;
                qk1Var2.getClass();
            }
            this.bufferEndSegment$volatile = qk1Var2;
            this._closeCause$volatile = b21.s;
            return;
        }
        vpa.c(te4.n(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof vb1) {
            vb1 vb1Var = (vb1) obj;
            qk1 qk1Var = b21.a;
            ky5 b2 = vb1Var.b(icc.a, null);
            if (b2 == null) {
                return false;
            }
            vb1Var.e(b2);
            return true;
        }
        no5.h(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof y11) {
            y11 y11Var = (y11) obj;
            xb1 xb1Var = y11Var.b;
            xb1Var.getClass();
            y11Var.b = null;
            y11Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            qk1 qk1Var = b21.a;
            ky5 b2 = xb1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            xb1Var.e(b2);
            return true;
        } else if (obj instanceof vb1) {
            vb1 vb1Var = (vb1) obj;
            qk1 qk1Var2 = b21.a;
            ky5 b3 = vb1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            vb1Var.e(b3);
            return true;
        } else {
            no5.h(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(qk1 qk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = qk1Var.h;
        Object l = qk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (fy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return b21.n;
                }
                if (qk1Var.k(i, l, obj)) {
                    g();
                    return b21.m;
                }
            }
        } else if (l == b21.d && qk1Var.k(i, l, b21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            qk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = qk1Var.l(i);
            if (l2 != null && l2 != b21.e) {
                if (l2 == b21.d) {
                    if (qk1Var.k(i, l2, b21.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        qk1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    ky5 ky5Var = b21.j;
                    if (l2 == ky5Var) {
                        return b21.o;
                    }
                    if (l2 == b21.h) {
                        return b21.o;
                    }
                    if (l2 == b21.l) {
                        g();
                        return b21.o;
                    } else if (l2 != b21.g && qk1Var.k(i, l2, b21.f)) {
                        boolean z = l2 instanceof src;
                        if (z) {
                            l2 = ((src) l2).a;
                        }
                        if (B(l2)) {
                            qk1Var.o(i, b21.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            qk1Var.n(i, null);
                            return obj4;
                        }
                        qk1Var.o(i, ky5Var);
                        qk1Var.i();
                        if (z) {
                            g();
                        }
                        return b21.o;
                    }
                }
            } else if (j < (fy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (qk1Var.k(i, l2, b21.h)) {
                    g();
                    return b21.o;
                }
            } else if (obj == null) {
                return b21.n;
            } else {
                if (qk1Var.k(i, l2, obj)) {
                    g();
                    return b21.m;
                }
            }
        }
    }

    public final int D(qk1 qk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        qk1Var.n(i, obj);
        if (z) {
            return E(qk1Var, i, obj, j, obj2, z);
        }
        Object l = qk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (qk1Var.k(i, null, b21.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (qk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof rrc) {
            qk1Var.n(i, null);
            if (A(l, obj)) {
                qk1Var.o(i, b21.i);
                return 0;
            }
            ky5 ky5Var = b21.k;
            if (qk1Var.h.getAndSet((i << 1) + 1, ky5Var) != ky5Var) {
                qk1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(qk1Var, i, obj, j, obj2, z);
    }

    public final int E(qk1 qk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = qk1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (qk1Var.k(i, null, b21.d)) {
                        break;
                    }
                } else if (z) {
                    if (qk1Var.k(i, null, b21.j)) {
                        qk1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (qk1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == b21.e) {
                if (qk1Var.k(i, l, b21.d)) {
                    break;
                }
            } else {
                ky5 ky5Var = b21.k;
                if (l == ky5Var) {
                    qk1Var.n(i, null);
                    return 5;
                } else if (l == b21.h) {
                    qk1Var.n(i, null);
                    return 5;
                } else if (l == b21.l) {
                    qk1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    qk1Var.n(i, null);
                    if (l instanceof src) {
                        l = ((src) l).a;
                    }
                    if (A(l, obj)) {
                        qk1Var.o(i, b21.i);
                        return 0;
                    }
                    if (qk1Var.h.getAndSet((i << 1) + 1, ky5Var) != ky5Var) {
                        qk1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        z11 z11Var = this;
        if (!z11Var.v()) {
            while (z11Var.j() <= j) {
                z11Var = this;
            }
            int i = b21.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = z11Var.j();
                    if (j3 != (fy.a.getLongVolatile(z11Var, j2) & 4611686018427387903L) || j3 != z11Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = fy.a;
                        long longVolatile = unsafe.getLongVolatile(z11Var, j2);
                        if (unsafe.compareAndSwapLong(z11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        z11Var = this;
                    }
                    while (true) {
                        long j4 = z11Var.j();
                        Unsafe unsafe2 = fy.a;
                        long longVolatile2 = unsafe2.getLongVolatile(z11Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == z11Var.j()) {
                            break;
                        } else if (!z) {
                            z11Var = this;
                            unsafe2.compareAndSwapLong(z11Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            z11Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = fy.a;
                        long longVolatile3 = unsafe3.getLongVolatile(z11Var, j2);
                        if (unsafe3.compareAndSwapLong(z11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        z11Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.fy2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z11.a(fy2, java.lang.Object):java.lang.Object");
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
        ky5 ky5Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        z11 z11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = fy.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(z11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                qk1 qk1Var = b21.a;
                if (unsafe4.compareAndSwapLong(z11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                z11Var = this;
            }
        }
        ky5 ky5Var2 = b21.s;
        while (true) {
            Unsafe unsafe5 = fy.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, ky5Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != ky5Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = fy.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = fy.a;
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
                Unsafe unsafe6 = fy.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    ky5Var = b21.q;
                } else {
                    ky5Var = b21.r;
                }
                ky5 ky5Var3 = ky5Var;
                do {
                    unsafe2 = fy.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, ky5Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                tac.a(1, objectVolatile);
                ((ws4) objectVolatile).invoke(k());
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
        z11 z11Var = this;
        Unsafe unsafe = fy.a;
        long longVolatile = unsafe.getLongVolatile(z11Var, F);
        long j = 1152921504606846975L;
        if (z11Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !z11Var.b(longVolatile & 1152921504606846975L);
        }
        ok1 ok1Var = pk1.b;
        if (z) {
            return ok1Var;
        }
        ky5 ky5Var = b21.j;
        qk1 qk1Var = (qk1) unsafe.getObjectVolatile(z11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(z11Var);
            long j2 = andIncrement & j;
            boolean r2 = z11Var.r(andIncrement, false);
            int i = b21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (qk1Var.d != j4) {
                qk1 i3 = z11Var.i(j4, qk1Var);
                if (i3 == null) {
                    if (r2) {
                        return new nk1(z11Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    qk1Var = i3;
                }
            }
            int D = z11Var.D(qk1Var, i2, obj, j2, ky5Var, r2);
            icc iccVar = icc.a;
            if (D != 0) {
                if (D != 1) {
                    rrc rrcVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    qk1Var.b();
                                }
                                j = 1152921504606846975L;
                                z11Var = this;
                            } else {
                                if (j2 < m()) {
                                    qk1Var.b();
                                }
                                return new nk1(n());
                            }
                        } else {
                            okb.g("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        qk1Var.i();
                        return new nk1(n());
                    } else {
                        if (ky5Var instanceof rrc) {
                            rrcVar = (rrc) ky5Var;
                        }
                        if (rrcVar != null) {
                            rrcVar.a(qk1Var, i2 + i);
                        }
                        qk1Var.i();
                        return ok1Var;
                    }
                } else {
                    return iccVar;
                }
            } else {
                qk1Var.b();
                return iccVar;
            }
        }
    }

    public final defpackage.qk1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z11.e(long):qk1");
    }

    public final void f(long j) {
        qk1 qk1Var = (qk1) fy.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = fy.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            z11 z11Var = this;
            if (unsafe.compareAndSwapLong(z11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = b21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (qk1Var.d != j4) {
                    qk1 h2 = z11Var.h(j4, qk1Var);
                    if (h2 != null) {
                        qk1Var = h2;
                    }
                }
                qk1 qk1Var2 = qk1Var;
                if (z11Var.C(qk1Var2, i, longVolatile, null) == b21.o) {
                    if (longVolatile < z11Var.o()) {
                        qk1Var2.b();
                    }
                } else {
                    qk1Var2.b();
                }
                this = z11Var;
                qk1Var = qk1Var2;
            }
            this = z11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = fy.a;
        long j = r;
        qk1 qk1Var = (qk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / b21.b;
            if (o() <= andIncrement) {
                if (qk1Var.d < j2 && qk1Var.c() != null) {
                    w(j2, qk1Var);
                }
                p(1L);
                return;
            }
            if (qk1Var.d != j2) {
                a21 a21Var = a21.a;
                while (true) {
                    b2 = df3.b(qk1Var, j2, a21Var);
                    if (w1f.b(b2)) {
                        break;
                    }
                    a2a a = w1f.a(b2);
                    while (true) {
                        a2a a2aVar = (a2a) fy.a.getObjectVolatile(this, j);
                        if (a2aVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = fy.a;
                                if (unsafe.compareAndSwapObject(this, r, a2aVar, a)) {
                                    if (a2aVar.f()) {
                                        a2aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == a2aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                qk1 qk1Var2 = null;
                if (w1f.b(b2)) {
                    t();
                    w(j2, qk1Var);
                    p(1L);
                } else {
                    qk1 qk1Var3 = (qk1) w1f.a(b2);
                    long j3 = qk1Var3.d;
                    if (j3 > j2) {
                        long j4 = b21.b * j3;
                        if (!fy.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        qk1Var2 = qk1Var3;
                    }
                }
                if (qk1Var2 != null) {
                    qk1Var = qk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % b21.b);
            Object l = qk1Var.l(i);
            boolean z = l instanceof rrc;
            long j5 = y;
            if (!z || andIncrement < fy.a.getLongVolatile(this, j5) || !qk1Var.k(i, l, b21.g)) {
                while (true) {
                    Object l2 = qk1Var.l(i);
                    if (l2 instanceof rrc) {
                        if (andIncrement < fy.a.getLongVolatile(this, j5)) {
                            if (qk1Var.k(i, l2, new src((rrc) l2))) {
                                break loop0;
                            }
                        } else if (qk1Var.k(i, l2, b21.g)) {
                            if (B(l2)) {
                                qk1Var.o(i, b21.d);
                                break;
                            } else {
                                qk1Var.o(i, b21.j);
                                qk1Var.i();
                            }
                        }
                    } else if (l2 != b21.j) {
                        if (l2 == null) {
                            if (qk1Var.k(i, l2, b21.e)) {
                                break loop0;
                            }
                        } else if (l2 == b21.d || l2 == b21.h || l2 == b21.i || l2 == b21.k || l2 == b21.l) {
                            break loop0;
                        } else if (l2 != b21.f) {
                            no5.h(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                qk1Var.o(i, b21.d);
                break;
            } else {
                qk1Var.o(i, b21.j);
                qk1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.qk1 h(long r16, defpackage.qk1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z11.h(long, qk1):qk1");
    }

    public final qk1 i(long j, qk1 qk1Var) {
        Object b2;
        qk1 qk1Var2;
        long j2;
        Unsafe unsafe;
        z11 z11Var = this;
        qk1 qk1Var3 = b21.a;
        a21 a21Var = a21.a;
        loop0: while (true) {
            b2 = df3.b(qk1Var, j, a21Var);
            if (w1f.b(b2)) {
                break;
            }
            a2a a = w1f.a(b2);
            while (true) {
                Unsafe unsafe2 = fy.a;
                long j3 = E;
                a2a a2aVar = (a2a) unsafe2.getObjectVolatile(z11Var, j3);
                if (a2aVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = fy.a;
                        if (unsafe.compareAndSwapObject(z11Var, E, a2aVar, a)) {
                            if (a2aVar.f()) {
                                a2aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(z11Var, j3) == a2aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        qk1 qk1Var4 = null;
        if (w1f.b(b2)) {
            z11Var.t();
            if (qk1Var.d * b21.b >= z11Var.m()) {
                return null;
            }
            qk1Var.b();
            return null;
        }
        qk1 qk1Var5 = (qk1) w1f.a(b2);
        long j4 = qk1Var5.d;
        if (j4 > j) {
            long j5 = j4 * b21.b;
            while (true) {
                Unsafe unsafe3 = fy.a;
                long j6 = F;
                long longVolatile = unsafe3.getLongVolatile(z11Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    qk1Var2 = qk1Var4;
                    j2 = j4;
                    break;
                }
                qk1Var2 = qk1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(z11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                z11Var = this;
                qk1Var4 = qk1Var2;
                j4 = j2;
            }
            if (j2 * b21.b < m()) {
                qk1Var5.b();
                return qk1Var2;
            }
            return qk1Var2;
        }
        return qk1Var5;
    }

    public final long j() {
        return fy.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) fy.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return fy.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return fy.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((fy.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z11.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(fy.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(fy.a.getLongVolatile(this, F), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z11.toString():java.lang.String");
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

    public final void w(long r7, defpackage.qk1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z11.w(long, qk1):void");
    }

    public final Object x(fy2 fy2Var, Object obj) {
        xb1 xb1Var = new xb1(1, hte.a(fy2Var));
        xb1Var.s();
        xb1Var.resumeWith(new ah9(n()));
        Object q = xb1Var.q();
        if (q == bz2.a) {
            return q;
        }
        return icc.a;
    }

    public final void y(Object obj, xb1 xb1Var) {
        xb1Var.resumeWith(new ah9(n()));
    }

    public final void z(rrc rrcVar, boolean z) {
        Throwable n2;
        if (rrcVar instanceof vb1) {
            fy2 fy2Var = (fy2) rrcVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            fy2Var.resumeWith(new ah9(n2));
        } else if (rrcVar instanceof y11) {
            y11 y11Var = (y11) rrcVar;
            xb1 xb1Var = y11Var.b;
            xb1Var.getClass();
            y11Var.b = null;
            y11Var.a = b21.l;
            Throwable k = y11Var.c.k();
            if (k == null) {
                xb1Var.resumeWith(Boolean.FALSE);
            } else {
                xb1Var.resumeWith(new ah9(k));
            }
        } else {
            no5.h(rrcVar, "Unexpected waiter: ");
        }
    }
}
