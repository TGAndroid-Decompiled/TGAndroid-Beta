package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class xa1 extends np3 implements va1, hy2, rsc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final kx2 d;
    public final xx2 e;

    static {
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xa1(int i, kx2 kx2Var) {
        super(i);
        this.d = kx2Var;
        this.e = kx2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.a;
    }

    public static Object D(up7 up7Var, Object obj, int i, mt4 mt4Var) {
        ta1 ta1Var;
        if (obj instanceof iq2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (mt4Var == null && !(up7Var instanceof ta1)) {
            return obj;
        }
        if (up7Var instanceof ta1) {
            ta1Var = (ta1) up7Var;
        } else {
            ta1Var = null;
        }
        return new gq2(obj, ta1Var, mt4Var, (CancellationException) null, 16);
    }

    public static void x(up7 up7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + up7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, mt4 mt4Var) {
        B(obj, this.c, mt4Var);
    }

    public final void B(Object obj, int i, mt4 mt4Var) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof up7) {
                Object D = D((up7) objectVolatile, obj, i, mt4Var);
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    xa1Var = this;
                    if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, D)) {
                        if (!xa1Var.w()) {
                            xa1Var.n();
                        }
                        xa1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(xa1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = xa1Var;
                    }
                }
            } else {
                xa1 xa1Var2 = this;
                if (objectVolatile instanceof za1) {
                    za1 za1Var = (za1) objectVolatile;
                    if (unsafe.compareAndSwapInt(za1Var, za1.c, 0, 1)) {
                        if (mt4Var != null) {
                            xa1Var2.k(mt4Var, za1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                d85.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = xa1Var;
        }
    }

    public final void C(ay2 ay2Var) {
        lp3 lp3Var;
        ay2 ay2Var2;
        int i;
        kx2 kx2Var = this.d;
        if (kx2Var instanceof lp3) {
            lp3Var = (lp3) kx2Var;
        } else {
            lp3Var = null;
        }
        if (lp3Var != null) {
            ay2Var2 = lp3Var.d;
        } else {
            ay2Var2 = null;
        }
        if (ay2Var2 == ay2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(edc.a, i, null);
    }

    public final sy5 E(Object obj, mt4 mt4Var) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof up7) {
                Object D = D((up7) objectVolatile, obj, this.c, mt4Var);
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    xa1Var = this;
                    if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, D)) {
                        boolean w = xa1Var.w();
                        sy5 sy5Var = y53.a;
                        if (!w) {
                            xa1Var.n();
                        }
                        return sy5Var;
                    } else if (unsafe2.getObjectVolatile(xa1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = xa1Var;
                    }
                }
            } else {
                return null;
            }
            this = xa1Var;
        }
    }

    @Override
    public final void a(z2a z2aVar, int i) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                xa1 xa1Var = this;
                if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    xa1Var.v(z2aVar);
                    return;
                }
                this = xa1Var;
            } else {
                llb.g("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final sy5 b(Object obj, mt4 mt4Var) {
        return E(obj, mt4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof up7)) {
                if (!(objectVolatile instanceof iq2)) {
                    if (objectVolatile instanceof gq2) {
                        gq2 gq2Var = (gq2) objectVolatile;
                        if (gq2Var.e == null) {
                            gq2 a = gq2.a(gq2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = ex.a;
                                xa1 xa1Var2 = this;
                                if (unsafe2.compareAndSwapObject(xa1Var2, n, objectVolatile, a)) {
                                    ta1 ta1Var = gq2Var.b;
                                    if (ta1Var != null) {
                                        xa1Var2.j(ta1Var, cancellationException);
                                    }
                                    mt4 mt4Var = gq2Var.c;
                                    if (mt4Var != null) {
                                        xa1Var2.k(mt4Var, cancellationException, gq2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(xa1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    xa1Var = xa1Var2;
                                    break;
                                } else {
                                    this = xa1Var2;
                                }
                            }
                        } else {
                            llb.g("Must be called at most once");
                            return;
                        }
                    } else {
                        xa1 xa1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        gq2 gq2Var2 = new gq2(objectVolatile, (ta1) null, (mt4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            gq2 gq2Var3 = gq2Var2;
                            Unsafe unsafe3 = ex.a;
                            xa1Var = xa1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xa1Var, n, objectVolatile, gq2Var3);
                            gq2Var2 = gq2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(xa1Var, j) != objectVolatile) {
                                break;
                            }
                            xa1Var3 = xa1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = xa1Var;
                } else {
                    return;
                }
            } else {
                llb.g("Not completed");
                return;
            }
        }
    }

    @Override
    public final kx2 d() {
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
        if (obj instanceof gq2) {
            return ((gq2) obj).a;
        }
        return obj;
    }

    @Override
    public final hy2 getCallerFrame() {
        kx2 kx2Var = this.d;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }

    @Override
    public final xx2 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(ta1 ta1Var, Throwable th) {
        try {
            ta1Var.a(th);
        } catch (Throwable th2) {
            tie.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(mt4 mt4Var, Throwable th, Object obj) {
        xx2 xx2Var = this.e;
        try {
            mt4Var.a(th, obj, xx2Var);
        } catch (Throwable th2) {
            tie.a(xx2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(z2a z2aVar, Throwable th) {
        xx2 xx2Var = this.e;
        int intVolatile = ex.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                z2aVar.h(intVolatile, xx2Var);
                return;
            } catch (Throwable th2) {
                tie.a(xx2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        llb.g("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof up7)) {
                return false;
            }
            if ((objectVolatile instanceof ta1) || (objectVolatile instanceof z2a)) {
                z = true;
            }
            za1 za1Var = new za1(this, th, z);
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1Var = this;
                if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, za1Var)) {
                    up7 up7Var = (up7) objectVolatile;
                    if (up7Var instanceof ta1) {
                        xa1Var.j((ta1) objectVolatile, th);
                    } else if (up7Var instanceof z2a) {
                        xa1Var.l((z2a) objectVolatile, th);
                    }
                    if (!xa1Var.w()) {
                        xa1Var.n();
                    }
                    xa1Var.o(xa1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(xa1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = xa1Var;
                }
            }
            this = xa1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ex.a;
        long j = h;
        rp3 rp3Var = (rp3) unsafe.getObjectVolatile(this, j);
        if (rp3Var == null) {
            return;
        }
        rp3Var.dispose();
        unsafe.putObjectVolatile(this, j, tp7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = ex.a;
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
                    kx2 kx2Var = this.d;
                    if (!z && (kx2Var instanceof lp3)) {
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
                            lp3 lp3Var = (lp3) kx2Var;
                            ay2 ay2Var = lp3Var.d;
                            xx2 context = lp3Var.e.getContext();
                            if (ay2Var.d(context)) {
                                ay2Var.c(context, this);
                                return;
                            }
                            k54 a = avb.a();
                            if (a.c >= 4294967296L) {
                                ks ksVar = a.e;
                                if (ksVar == null) {
                                    ksVar = new ks();
                                    a.e = ksVar;
                                }
                                ksVar.addLast(this);
                                return;
                            }
                            a.g(true);
                            try {
                                qne.a(this, kx2Var, true);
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
                    qne.a(this, kx2Var, z);
                    return;
                }
                llb.g("Already resumed");
                return;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = xa1Var;
        }
    }

    public Throwable p(wx5 wx5Var) {
        return wx5Var.getCancellationException();
    }

    public final Object q() {
        ix5 ix5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof iq2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (ix5Var = (ix5) this.e.get(sh5.c)) != null && !ix5Var.isActive()) {
                            CancellationException cancellationException = ix5Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((iq2) r).a;
                }
                llb.g("Already suspended");
                return null;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((rp3) unsafe.getObjectVolatile(xa1Var, h)) == null) {
                    xa1Var.t();
                }
                if (w) {
                    xa1Var.z();
                }
                return gy2.a;
            }
            this = xa1Var;
        }
    }

    public final Object r() {
        return ex.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = yh9.a(obj);
        if (a != null) {
            obj = new iq2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        rp3 t = t();
        if (t != null && !(r() instanceof up7)) {
            t.dispose();
            ex.a.putObjectVolatile(this, h, tp7.a);
        }
    }

    public final rp3 t() {
        ix5 ix5Var = (ix5) this.e.get(sh5.c);
        if (ix5Var == null) {
            return null;
        }
        rp3 c = yue.c(ix5Var, true, new fh2(this));
        while (true) {
            Unsafe unsafe = ex.a;
            long j = h;
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapObject(xa1Var, j, (Object) null, c) || unsafe.getObjectVolatile(xa1Var, j) != null) {
                break;
            }
            this = xa1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(x93.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof up7) {
            str = "Active";
        } else if (r instanceof za1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(x93.a(this));
        return sb.toString();
    }

    public final void u(ws4 ws4Var) {
        v(new sa1(ws4Var, (byte) 1));
    }

    public final void v(defpackage.up7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa1.v(up7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (ex.a.getObjectVolatile((lp3) this.d, lp3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa1.z():void");
    }
}
