package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class xb1 extends ar3 implements vb1, ey2, qxf {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final hx2 d;
    public final ux2 e;

    static {
        Unsafe unsafe = jy.a;
        f = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xb1(int i, hx2 hx2Var) {
        super(i);
        this.d = hx2Var;
        this.e = hx2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(es7 es7Var, Object obj, int i, xu4 xu4Var) {
        tb1 tb1Var;
        if (obj instanceof fq2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (xu4Var == null && !(es7Var instanceof tb1)) {
            return obj;
        }
        if (es7Var instanceof tb1) {
            tb1Var = (tb1) es7Var;
        } else {
            tb1Var = null;
        }
        return new dq2(obj, tb1Var, xu4Var, (CancellationException) null, 16);
    }

    public static void x(es7 es7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + es7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, xu4 xu4Var) {
        B(obj, this.c, xu4Var);
    }

    public final void B(Object obj, int i, xu4 xu4Var) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof es7) {
                Object D = D((es7) objectVolatile, obj, i, xu4Var);
                while (true) {
                    Unsafe unsafe2 = jy.a;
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
                        if (xu4Var != null) {
                            xb1Var2.k(xu4Var, zb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                c85.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = xb1Var;
        }
    }

    public final void C(xx2 xx2Var) {
        yq3 yq3Var;
        xx2 xx2Var2;
        int i;
        hx2 hx2Var = this.d;
        if (hx2Var instanceof yq3) {
            yq3Var = (yq3) hx2Var;
        } else {
            yq3Var = null;
        }
        if (yq3Var != null) {
            xx2Var2 = yq3Var.d;
        } else {
            xx2Var2 = null;
        }
        if (xx2Var2 == xx2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(fgf.a, i, null);
    }

    public final xt2 E(Object obj, xu4 xu4Var) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof es7) {
                Object D = D((es7) objectVolatile, obj, this.c, xu4Var);
                while (true) {
                    Unsafe unsafe2 = jy.a;
                    xb1Var = this;
                    if (unsafe2.compareAndSwapObject(xb1Var, n, objectVolatile, D)) {
                        boolean w = xb1Var.w();
                        xt2 xt2Var = d73.a;
                        if (!w) {
                            xb1Var.n();
                        }
                        return xt2Var;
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
    public final void a(j3a j3aVar, int i) {
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                xb1 xb1Var = this;
                if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    xb1Var.v(j3aVar);
                    return;
                }
                this = xb1Var;
            } else {
                une.b("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final xt2 b(Object obj, xu4 xu4Var) {
        return E(obj, xu4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof es7)) {
                if (!(objectVolatile instanceof fq2)) {
                    if (objectVolatile instanceof dq2) {
                        dq2 dq2Var = (dq2) objectVolatile;
                        if (dq2Var.e == null) {
                            dq2 a = dq2.a(dq2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = jy.a;
                                xb1 xb1Var2 = this;
                                if (unsafe2.compareAndSwapObject(xb1Var2, n, objectVolatile, a)) {
                                    tb1 tb1Var = dq2Var.b;
                                    if (tb1Var != null) {
                                        xb1Var2.j(tb1Var, cancellationException);
                                    }
                                    xu4 xu4Var = dq2Var.c;
                                    if (xu4Var != null) {
                                        xb1Var2.k(xu4Var, cancellationException, dq2Var.a);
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
                            une.b("Must be called at most once");
                            return;
                        }
                    } else {
                        xb1 xb1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        dq2 dq2Var2 = new dq2(objectVolatile, (tb1) null, (xu4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            dq2 dq2Var3 = dq2Var2;
                            Unsafe unsafe3 = jy.a;
                            xb1Var = xb1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xb1Var, n, objectVolatile, dq2Var3);
                            dq2Var2 = dq2Var3;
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
                une.b("Not completed");
                return;
            }
        }
    }

    @Override
    public final hx2 d() {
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
        if (obj instanceof dq2) {
            return ((dq2) obj).a;
        }
        return obj;
    }

    @Override
    public final ey2 getCallerFrame() {
        hx2 hx2Var = this.d;
        if (hx2Var instanceof ey2) {
            return (ey2) hx2Var;
        }
        return null;
    }

    @Override
    public final ux2 getContext() {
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
            wqh.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(xu4 xu4Var, Throwable th, Object obj) {
        ux2 ux2Var = this.e;
        try {
            xu4Var.a(th, obj, ux2Var);
        } catch (Throwable th2) {
            wqh.a(ux2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(j3a j3aVar, Throwable th) {
        ux2 ux2Var = this.e;
        int intVolatile = jy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                j3aVar.h(intVolatile, ux2Var);
                return;
            } catch (Throwable th2) {
                wqh.a(ux2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        une.b("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof es7)) {
                return false;
            }
            if ((objectVolatile instanceof tb1) || (objectVolatile instanceof j3a)) {
                z = true;
            }
            zb1 zb1Var = new zb1(this, th, z);
            while (true) {
                Unsafe unsafe2 = jy.a;
                xb1Var = this;
                if (unsafe2.compareAndSwapObject(xb1Var, n, objectVolatile, zb1Var)) {
                    es7 es7Var = (es7) objectVolatile;
                    if (es7Var instanceof tb1) {
                        xb1Var.j((tb1) objectVolatile, th);
                    } else if (es7Var instanceof j3a) {
                        xb1Var.l((j3a) objectVolatile, th);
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
        Unsafe unsafe = jy.a;
        long j = h;
        er3 er3Var = (er3) unsafe.getObjectVolatile(this, j);
        if (er3Var == null) {
            return;
        }
        er3Var.dispose();
        unsafe.putObjectVolatile(this, j, ds7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = jy.a;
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
                    hx2 hx2Var = this.d;
                    if (!z && (hx2Var instanceof yq3)) {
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
                            yq3 yq3Var = (yq3) hx2Var;
                            xx2 xx2Var = yq3Var.d;
                            ux2 context = yq3Var.e.getContext();
                            if (xx2Var.e(context)) {
                                xx2Var.d(context, this);
                                return;
                            }
                            f64 a = yxe.a();
                            if (a.c >= 4294967296L) {
                                wt wtVar = a.e;
                                if (wtVar == null) {
                                    wtVar = new wt();
                                    a.e = wtVar;
                                }
                                wtVar.addLast(this);
                                return;
                            }
                            a.j(true);
                            try {
                                duh.a(this, hx2Var, true);
                                do {
                                } while (a.m());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    duh.a(this, hx2Var, z);
                    return;
                }
                une.b("Already resumed");
                return;
            }
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = xb1Var;
        }
    }

    public Throwable p(lz5 lz5Var) {
        return lz5Var.getCancellationException();
    }

    public final Object q() {
        xy5 xy5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof fq2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (xy5Var = (xy5) this.e.get(fk7.c)) != null && !xy5Var.isActive()) {
                            CancellationException cancellationException = xy5Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((fq2) r).a;
                }
                une.b("Already suspended");
                return null;
            }
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((er3) unsafe.getObjectVolatile(xb1Var, h)) == null) {
                    xb1Var.t();
                }
                if (w) {
                    xb1Var.z();
                }
                return dy2.a;
            }
            this = xb1Var;
        }
    }

    public final Object r() {
        return jy.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = pi9.a(obj);
        if (a != null) {
            obj = new fq2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        er3 t = t();
        if (t != null && !(r() instanceof es7)) {
            t.dispose();
            jy.a.putObjectVolatile(this, h, ds7.a);
        }
    }

    public final er3 t() {
        xy5 xy5Var = (xy5) this.e.get(fk7.c);
        if (xy5Var == null) {
            return null;
        }
        er3 c = s1i.c(xy5Var, true, new eh2(this));
        while (true) {
            Unsafe unsafe = jy.a;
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
        sb.append(x93.b(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof es7) {
            str = "Active";
        } else if (r instanceof zb1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(x93.a(this));
        return sb.toString();
    }

    public final void u(hu4 hu4Var) {
        v(new sb1(hu4Var, (byte) 1));
    }

    public final void v(defpackage.es7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb1.v(es7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (jy.a.getObjectVolatile((yq3) this.d, yq3.n) != null) {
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
