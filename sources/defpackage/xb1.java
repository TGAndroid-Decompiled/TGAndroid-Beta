package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class xb1 extends hq3 implements vb1, cz2, rrc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final fy2 d;
    public final sy2 e;

    static {
        Unsafe unsafe = fy.a;
        f = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xb1(int i, fy2 fy2Var) {
        super(i);
        this.d = fy2Var;
        this.e = fy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.a;
    }

    public static Object D(xo7 xo7Var, Object obj, int i, mt4 mt4Var) {
        tb1 tb1Var;
        if (obj instanceof er2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (mt4Var == null && !(xo7Var instanceof tb1)) {
            return obj;
        }
        if (xo7Var instanceof tb1) {
            tb1Var = (tb1) xo7Var;
        } else {
            tb1Var = null;
        }
        return new cr2(obj, tb1Var, mt4Var, (CancellationException) null, 16);
    }

    public static void x(xo7 xo7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + xo7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, mt4 mt4Var) {
        B(obj, this.c, mt4Var);
    }

    public final void B(Object obj, int i, mt4 mt4Var) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof xo7) {
                Object D = D((xo7) objectVolatile, obj, i, mt4Var);
                while (true) {
                    Unsafe unsafe2 = fy.a;
                    xb1Var = this;
                    if (unsafe2.compareAndSwapObject(xb1Var, n, objectVolatile, D)) {
                        if (!xb1Var.w()) {
                            xb1Var.n();
                        }
                        xb1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(xb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = xb1Var;
                    }
                }
            } else {
                xb1 xb1Var2 = this;
                if (objectVolatile instanceof zb1) {
                    zb1 zb1Var = (zb1) objectVolatile;
                    if (unsafe.compareAndSwapInt(zb1Var, zb1.c, 0, 1)) {
                        if (mt4Var != null) {
                            xb1Var2.k(mt4Var, zb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                no5.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = xb1Var;
        }
    }

    public final void C(vy2 vy2Var) {
        fq3 fq3Var;
        vy2 vy2Var2;
        int i;
        fy2 fy2Var = this.d;
        if (fy2Var instanceof fq3) {
            fq3Var = (fq3) fy2Var;
        } else {
            fq3Var = null;
        }
        if (fq3Var != null) {
            vy2Var2 = fq3Var.d;
        } else {
            vy2Var2 = null;
        }
        if (vy2Var2 == vy2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(icc.a, i, null);
    }

    public final ky5 E(Object obj, mt4 mt4Var) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof xo7) {
                Object D = D((xo7) objectVolatile, obj, this.c, mt4Var);
                while (true) {
                    Unsafe unsafe2 = fy.a;
                    xb1Var = this;
                    if (unsafe2.compareAndSwapObject(xb1Var, n, objectVolatile, D)) {
                        boolean w = xb1Var.w();
                        ky5 ky5Var = u63.a;
                        if (!w) {
                            xb1Var.n();
                        }
                        return ky5Var;
                    } else if (unsafe2.getObjectVolatile(xb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = xb1Var;
                    }
                }
            } else {
                return null;
            }
            this = xb1Var;
        }
    }

    @Override
    public final void a(a2a a2aVar, int i) {
        while (true) {
            Unsafe unsafe = fy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                xb1 xb1Var = this;
                if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    xb1Var.v(a2aVar);
                    return;
                }
                this = xb1Var;
            } else {
                okb.g("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final ky5 b(Object obj, mt4 mt4Var) {
        return E(obj, mt4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof xo7)) {
                if (!(objectVolatile instanceof er2)) {
                    if (objectVolatile instanceof cr2) {
                        cr2 cr2Var = (cr2) objectVolatile;
                        if (cr2Var.e == null) {
                            cr2 a = cr2.a(cr2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = fy.a;
                                xb1 xb1Var2 = this;
                                if (unsafe2.compareAndSwapObject(xb1Var2, n, objectVolatile, a)) {
                                    tb1 tb1Var = cr2Var.b;
                                    if (tb1Var != null) {
                                        xb1Var2.j(tb1Var, cancellationException);
                                    }
                                    mt4 mt4Var = cr2Var.c;
                                    if (mt4Var != null) {
                                        xb1Var2.k(mt4Var, cancellationException, cr2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(xb1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    xb1Var = xb1Var2;
                                    break;
                                } else {
                                    this = xb1Var2;
                                }
                            }
                        } else {
                            okb.g("Must be called at most once");
                            return;
                        }
                    } else {
                        xb1 xb1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        cr2 cr2Var2 = new cr2(objectVolatile, (tb1) null, (mt4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            cr2 cr2Var3 = cr2Var2;
                            Unsafe unsafe3 = fy.a;
                            xb1Var = xb1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xb1Var, n, objectVolatile, cr2Var3);
                            cr2Var2 = cr2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(xb1Var, j) != objectVolatile) {
                                break;
                            }
                            xb1Var3 = xb1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = xb1Var;
                } else {
                    return;
                }
            } else {
                okb.g("Not completed");
                return;
            }
        }
    }

    @Override
    public final fy2 d() {
        return this.d;
    }

    @Override
    public final void e(Object obj) {
        o(this.c);
    }

    @Override
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override
    public final Object g(Object obj) {
        if (obj instanceof cr2) {
            return ((cr2) obj).a;
        }
        return obj;
    }

    @Override
    public final cz2 getCallerFrame() {
        fy2 fy2Var = this.d;
        if (fy2Var instanceof cz2) {
            return (cz2) fy2Var;
        }
        return null;
    }

    @Override
    public final sy2 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(tb1 tb1Var, Throwable th) {
        try {
            tb1Var.a(th);
        } catch (Throwable th2) {
            hhe.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(mt4 mt4Var, Throwable th, Object obj) {
        sy2 sy2Var = this.e;
        try {
            mt4Var.a(th, obj, sy2Var);
        } catch (Throwable th2) {
            hhe.a(sy2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(a2a a2aVar, Throwable th) {
        sy2 sy2Var = this.e;
        int intVolatile = fy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                a2aVar.h(intVolatile, sy2Var);
                return;
            } catch (Throwable th2) {
                hhe.a(sy2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        okb.g("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof xo7)) {
                return false;
            }
            if ((objectVolatile instanceof tb1) || (objectVolatile instanceof a2a)) {
                z = true;
            }
            zb1 zb1Var = new zb1(this, th, z);
            while (true) {
                Unsafe unsafe2 = fy.a;
                xb1Var = this;
                if (unsafe2.compareAndSwapObject(xb1Var, n, objectVolatile, zb1Var)) {
                    xo7 xo7Var = (xo7) objectVolatile;
                    if (xo7Var instanceof tb1) {
                        xb1Var.j((tb1) objectVolatile, th);
                    } else if (xo7Var instanceof a2a) {
                        xb1Var.l((a2a) objectVolatile, th);
                    }
                    if (!xb1Var.w()) {
                        xb1Var.n();
                    }
                    xb1Var.o(xb1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(xb1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = xb1Var;
                }
            }
            this = xb1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = fy.a;
        long j = h;
        lq3 lq3Var = (lq3) unsafe.getObjectVolatile(this, j);
        if (lq3Var == null) {
            return;
        }
        lq3Var.dispose();
        unsafe.putObjectVolatile(this, j, wo7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    boolean z3 = false;
                    if (i == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fy2 fy2Var = this.d;
                    if (!z && (fy2Var instanceof fq3)) {
                        if (i != 1 && i != 2) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        int i3 = this.c;
                        if (i3 == 1 || i3 == 2) {
                            z3 = true;
                        }
                        if (z2 == z3) {
                            fq3 fq3Var = (fq3) fy2Var;
                            vy2 vy2Var = fq3Var.d;
                            sy2 context = fq3Var.e.getContext();
                            if (vy2Var.d(context)) {
                                vy2Var.c(context, this);
                                return;
                            }
                            d64 a = fub.a();
                            if (a.c >= 4294967296L) {
                                lt ltVar = a.e;
                                if (ltVar == null) {
                                    ltVar = new lt();
                                    a.e = ltVar;
                                }
                                ltVar.addLast(this);
                                return;
                            }
                            a.g(true);
                            try {
                                fme.a(this, fy2Var, true);
                                do {
                                } while (a.i());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    fme.a(this, fy2Var, z);
                    return;
                }
                okb.g("Already resumed");
                return;
            }
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = xb1Var;
        }
    }

    public Throwable p(ox5 ox5Var) {
        return ox5Var.getCancellationException();
    }

    public final Object q() {
        ax5 ax5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = fy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof er2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (ax5Var = (ax5) this.e.get(jh5.c)) != null && !ax5Var.isActive()) {
                            CancellationException cancellationException = ax5Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((er2) r).a;
                }
                okb.g("Already suspended");
                return null;
            }
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((lq3) unsafe.getObjectVolatile(xb1Var, h)) == null) {
                    xb1Var.t();
                }
                if (w) {
                    xb1Var.z();
                }
                return bz2.a;
            }
            this = xb1Var;
        }
    }

    public final Object r() {
        return fy.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = bh9.a(obj);
        if (a != null) {
            obj = new er2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        lq3 t = t();
        if (t != null && !(r() instanceof xo7)) {
            t.dispose();
            fy.a.putObjectVolatile(this, h, wo7.a);
        }
    }

    public final lq3 t() {
        ax5 ax5Var = (ax5) this.e.get(jh5.c);
        if (ax5Var == null) {
            return null;
        }
        lq3 c = qte.c(ax5Var, true, new di2(this));
        while (true) {
            Unsafe unsafe = fy.a;
            long j = h;
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapObject(xb1Var, j, (Object) null, c) || unsafe.getObjectVolatile(xb1Var, j) != null) {
                break;
            }
            this = xb1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(ta3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof xo7) {
            str = "Active";
        } else if (r instanceof zb1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(ta3.a(this));
        return sb.toString();
    }

    public final void u(ws4 ws4Var) {
        v(new sb1(ws4Var, (byte) 1));
    }

    public final void v(defpackage.xo7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb1.v(xo7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (fy.a.getObjectVolatile((fq3) this.d, fq3.n) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb1.z():void");
    }
}
