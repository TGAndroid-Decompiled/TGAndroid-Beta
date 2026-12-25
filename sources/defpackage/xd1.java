package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class xd1 extends uv3 implements vd1, s23, pad {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final v13 d;
    public final i23 e;

    static {
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(xd1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xd1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xd1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xd1(int i, v13 v13Var) {
        super(i);
        this.d = v13Var;
        this.e = v13Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(d28 d28Var, Object obj, int i, q15 q15Var) {
        td1 td1Var;
        if (obj instanceof pu2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (q15Var == null && !(d28Var instanceof td1)) {
            return obj;
        }
        if (d28Var instanceof td1) {
            td1Var = (td1) d28Var;
        } else {
            td1Var = null;
        }
        return new nu2(obj, td1Var, q15Var, (CancellationException) null, 16);
    }

    public static void x(d28 d28Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + d28Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, q15 q15Var) {
        B(obj, this.c, q15Var);
    }

    public final void B(Object obj, int i, q15 q15Var) {
        xd1 xd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof d28) {
                Object D = D((d28) objectVolatile, obj, i, q15Var);
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    xd1Var = this;
                    if (unsafe2.compareAndSwapObject(xd1Var, n, objectVolatile, D)) {
                        if (!xd1Var.w()) {
                            xd1Var.n();
                        }
                        xd1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(xd1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = xd1Var;
                    }
                }
            } else {
                xd1 xd1Var2 = this;
                if (objectVolatile instanceof zd1) {
                    zd1 zd1Var = (zd1) objectVolatile;
                    if (unsafe.compareAndSwapInt(zd1Var, zd1.c, 0, 1)) {
                        if (q15Var != null) {
                            xd1Var2.k(q15Var, zd1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                bf5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = xd1Var;
        }
    }

    public final void C(l23 l23Var) {
        sv3 sv3Var;
        l23 l23Var2;
        int i;
        v13 v13Var = this.d;
        if (v13Var instanceof sv3) {
            sv3Var = (sv3) v13Var;
        } else {
            sv3Var = null;
        }
        if (sv3Var != null) {
            l23Var2 = sv3Var.d;
        } else {
            l23Var2 = null;
        }
        if (l23Var2 == l23Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(etc.a, i, null);
    }

    public final a36 E(Object obj, q15 q15Var) {
        xd1 xd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof d28) {
                Object D = D((d28) objectVolatile, obj, this.c, q15Var);
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    xd1Var = this;
                    if (unsafe2.compareAndSwapObject(xd1Var, n, objectVolatile, D)) {
                        boolean w = xd1Var.w();
                        a36 a36Var = na3.a;
                        if (!w) {
                            xd1Var.n();
                        }
                        return a36Var;
                    } else if (unsafe2.getObjectVolatile(xd1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = xd1Var;
                    }
                }
            } else {
                return null;
            }
            this = xd1Var;
        }
    }

    @Override
    public final void a(rga rgaVar, int i) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                xd1 xd1Var = this;
                if (unsafe.compareAndSwapInt(xd1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    xd1Var.v(rgaVar);
                    return;
                }
                this = xd1Var;
            } else {
                qac.g("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final a36 b(Object obj, q15 q15Var) {
        return E(obj, q15Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xd1 xd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof d28)) {
                if (!(objectVolatile instanceof pu2)) {
                    if (objectVolatile instanceof nu2) {
                        nu2 nu2Var = (nu2) objectVolatile;
                        if (nu2Var.e == null) {
                            nu2 a = nu2.a(nu2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = ez.a;
                                xd1 xd1Var2 = this;
                                if (unsafe2.compareAndSwapObject(xd1Var2, n, objectVolatile, a)) {
                                    td1 td1Var = nu2Var.b;
                                    if (td1Var != null) {
                                        xd1Var2.j(td1Var, cancellationException);
                                    }
                                    q15 q15Var = nu2Var.c;
                                    if (q15Var != null) {
                                        xd1Var2.k(q15Var, cancellationException, nu2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(xd1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    xd1Var = xd1Var2;
                                    break;
                                } else {
                                    this = xd1Var2;
                                }
                            }
                        } else {
                            qac.g("Must be called at most once");
                            return;
                        }
                    } else {
                        xd1 xd1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        nu2 nu2Var2 = new nu2(objectVolatile, (td1) null, (q15) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            nu2 nu2Var3 = nu2Var2;
                            Unsafe unsafe3 = ez.a;
                            xd1Var = xd1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xd1Var, n, objectVolatile, nu2Var3);
                            nu2Var2 = nu2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(xd1Var, j) != objectVolatile) {
                                break;
                            }
                            xd1Var3 = xd1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = xd1Var;
                } else {
                    return;
                }
            } else {
                qac.g("Not completed");
                return;
            }
        }
    }

    @Override
    public final v13 d() {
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
        if (obj instanceof nu2) {
            return ((nu2) obj).a;
        }
        return obj;
    }

    @Override
    public final s23 getCallerFrame() {
        v13 v13Var = this.d;
        if (v13Var instanceof s23) {
            return (s23) v13Var;
        }
        return null;
    }

    @Override
    public final i23 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(td1 td1Var, Throwable th) {
        try {
            td1Var.a(th);
        } catch (Throwable th2) {
            m2f.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(q15 q15Var, Throwable th, Object obj) {
        i23 i23Var = this.e;
        try {
            q15Var.a(th, obj, i23Var);
        } catch (Throwable th2) {
            m2f.a(i23Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(rga rgaVar, Throwable th) {
        i23 i23Var = this.e;
        int intVolatile = ez.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                rgaVar.h(intVolatile, i23Var);
                return;
            } catch (Throwable th2) {
                m2f.a(i23Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        qac.g("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        xd1 xd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof d28)) {
                return false;
            }
            if ((objectVolatile instanceof td1) || (objectVolatile instanceof rga)) {
                z = true;
            }
            zd1 zd1Var = new zd1(this, th, z);
            while (true) {
                Unsafe unsafe2 = ez.a;
                xd1Var = this;
                if (unsafe2.compareAndSwapObject(xd1Var, n, objectVolatile, zd1Var)) {
                    d28 d28Var = (d28) objectVolatile;
                    if (d28Var instanceof td1) {
                        xd1Var.j((td1) objectVolatile, th);
                    } else if (d28Var instanceof rga) {
                        xd1Var.l((rga) objectVolatile, th);
                    }
                    if (!xd1Var.w()) {
                        xd1Var.n();
                    }
                    xd1Var.o(xd1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(xd1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = xd1Var;
                }
            }
            this = xd1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ez.a;
        long j = h;
        yv3 yv3Var = (yv3) unsafe.getObjectVolatile(this, j);
        if (yv3Var == null) {
            return;
        }
        yv3Var.dispose();
        unsafe.putObjectVolatile(this, j, c28.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = ez.a;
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
                    v13 v13Var = this.d;
                    if (!z && (v13Var instanceof sv3)) {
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
                            sv3 sv3Var = (sv3) v13Var;
                            l23 l23Var = sv3Var.d;
                            i23 context = sv3Var.e.getContext();
                            if (l23Var.e(context)) {
                                l23Var.d(context, this);
                                return;
                            }
                            zb4 a = mac.a();
                            if (a.c >= 4294967296L) {
                                lu luVar = a.e;
                                if (luVar == null) {
                                    luVar = new lu();
                                    a.e = luVar;
                                }
                                luVar.addLast(this);
                                return;
                            }
                            a.j(true);
                            try {
                                j6f.a(this, v13Var, true);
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
                    j6f.a(this, v13Var, z);
                    return;
                }
                qac.g("Already resumed");
                return;
            }
            xd1 xd1Var = this;
            if (unsafe.compareAndSwapInt(xd1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = xd1Var;
        }
    }

    public Throwable p(s86 s86Var) {
        return s86Var.getCancellationException();
    }

    public final Object q() {
        e86 e86Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof pu2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (e86Var = (e86) this.e.get(zt7.b)) != null && !e86Var.isActive()) {
                            CancellationException cancellationException = e86Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((pu2) r).a;
                }
                qac.g("Already suspended");
                return null;
            }
            xd1 xd1Var = this;
            if (unsafe.compareAndSwapInt(xd1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((yv3) unsafe.getObjectVolatile(xd1Var, h)) == null) {
                    xd1Var.t();
                }
                if (w) {
                    xd1Var.z();
                }
                return r23.a;
            }
            this = xd1Var;
        }
    }

    public final Object r() {
        return ez.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = uu9.a(obj);
        if (a != null) {
            obj = new pu2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        yv3 t = t();
        if (t != null && !(r() instanceof d28)) {
            t.dispose();
            ez.a.putObjectVolatile(this, h, c28.a);
        }
    }

    public final yv3 t() {
        e86 e86Var = (e86) this.e.get(zt7.b);
        if (e86Var == null) {
            return null;
        }
        yv3 c = ief.c(e86Var, true, new kl2(this));
        while (true) {
            Unsafe unsafe = ez.a;
            long j = h;
            xd1 xd1Var = this;
            if (unsafe.compareAndSwapObject(xd1Var, j, (Object) null, c) || unsafe.getObjectVolatile(xd1Var, j) != null) {
                break;
            }
            this = xd1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(oe3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof d28) {
            str = "Active";
        } else if (r instanceof zd1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(oe3.a(this));
        return sb.toString();
    }

    public final void u(a15 a15Var) {
        v(new sd1(a15Var, (byte) 1));
    }

    public final void v(defpackage.d28 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd1.v(d28):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (ez.a.getObjectVolatile((sv3) this.d, sv3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd1.z():void");
    }
}
