package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class xa1 extends kp3 implements va1, fy2, hrc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final ix2 d;
    public final vx2 e;

    static {
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xa1(int i, ix2 ix2Var) {
        super(i);
        this.d = ix2Var;
        this.e = ix2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.a;
    }

    public static Object D(no7 no7Var, Object obj, int i, ht4 ht4Var) {
        ta1 ta1Var;
        if (obj instanceof hq2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (ht4Var == null && !(no7Var instanceof ta1)) {
            return obj;
        }
        if (no7Var instanceof ta1) {
            ta1Var = (ta1) no7Var;
        } else {
            ta1Var = null;
        }
        return new fq2(obj, ta1Var, ht4Var, (CancellationException) null, 16);
    }

    public static void x(no7 no7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + no7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, ht4 ht4Var) {
        B(obj, this.c, ht4Var);
    }

    public final void B(Object obj, int i, ht4 ht4Var) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof no7) {
                Object D = D((no7) objectVolatile, obj, i, ht4Var);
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
                        if (ht4Var != null) {
                            xa1Var2.k(ht4Var, za1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                kr5.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = xa1Var;
        }
    }

    public final void C(yx2 yx2Var) {
        ip3 ip3Var;
        yx2 yx2Var2;
        int i;
        ix2 ix2Var = this.d;
        if (ix2Var instanceof ip3) {
            ip3Var = (ip3) ix2Var;
        } else {
            ip3Var = null;
        }
        if (ip3Var != null) {
            yx2Var2 = ip3Var.d;
        } else {
            yx2Var2 = null;
        }
        if (yx2Var2 == yx2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(xbc.a, i, null);
    }

    public final px5 E(Object obj, ht4 ht4Var) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof no7) {
                Object D = D((no7) objectVolatile, obj, this.c, ht4Var);
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    xa1Var = this;
                    if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, D)) {
                        boolean w = xa1Var.w();
                        px5 px5Var = w53.a;
                        if (!w) {
                            xa1Var.n();
                        }
                        return px5Var;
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
    public final void a(s1a s1aVar, int i) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                xa1 xa1Var = this;
                if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    xa1Var.v(s1aVar);
                    return;
                }
                this = xa1Var;
            } else {
                wtb.i("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final px5 b(Object obj, ht4 ht4Var) {
        return E(obj, ht4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof no7)) {
                if (!(objectVolatile instanceof hq2)) {
                    if (objectVolatile instanceof fq2) {
                        fq2 fq2Var = (fq2) objectVolatile;
                        if (fq2Var.e == null) {
                            fq2 a = fq2.a(fq2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = ex.a;
                                xa1 xa1Var2 = this;
                                if (unsafe2.compareAndSwapObject(xa1Var2, n, objectVolatile, a)) {
                                    ta1 ta1Var = fq2Var.b;
                                    if (ta1Var != null) {
                                        xa1Var2.j(ta1Var, cancellationException);
                                    }
                                    ht4 ht4Var = fq2Var.c;
                                    if (ht4Var != null) {
                                        xa1Var2.k(ht4Var, cancellationException, fq2Var.a);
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
                            wtb.i("Must be called at most once");
                            return;
                        }
                    } else {
                        xa1 xa1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        fq2 fq2Var2 = new fq2(objectVolatile, (ta1) null, (ht4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            fq2 fq2Var3 = fq2Var2;
                            Unsafe unsafe3 = ex.a;
                            xa1Var = xa1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xa1Var, n, objectVolatile, fq2Var3);
                            fq2Var2 = fq2Var3;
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
                wtb.i("Not completed");
                return;
            }
        }
    }

    @Override
    public final ix2 d() {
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
        if (obj instanceof fq2) {
            return ((fq2) obj).a;
        }
        return obj;
    }

    @Override
    public final fy2 getCallerFrame() {
        ix2 ix2Var = this.d;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }

    @Override
    public final vx2 getContext() {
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
            pge.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(ht4 ht4Var, Throwable th, Object obj) {
        vx2 vx2Var = this.e;
        try {
            ht4Var.a(th, obj, vx2Var);
        } catch (Throwable th2) {
            pge.a(vx2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(s1a s1aVar, Throwable th) {
        vx2 vx2Var = this.e;
        int intVolatile = ex.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                s1aVar.h(intVolatile, vx2Var);
                return;
            } catch (Throwable th2) {
                pge.a(vx2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        wtb.i("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof no7)) {
                return false;
            }
            if ((objectVolatile instanceof ta1) || (objectVolatile instanceof s1a)) {
                z = true;
            }
            za1 za1Var = new za1(this, th, z);
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1Var = this;
                if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, za1Var)) {
                    no7 no7Var = (no7) objectVolatile;
                    if (no7Var instanceof ta1) {
                        xa1Var.j((ta1) objectVolatile, th);
                    } else if (no7Var instanceof s1a) {
                        xa1Var.l((s1a) objectVolatile, th);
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
        op3 op3Var = (op3) unsafe.getObjectVolatile(this, j);
        if (op3Var == null) {
            return;
        }
        op3Var.dispose();
        unsafe.putObjectVolatile(this, j, mo7.a);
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
                    ix2 ix2Var = this.d;
                    if (!z && (ix2Var instanceof ip3)) {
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
                            ip3 ip3Var = (ip3) ix2Var;
                            yx2 yx2Var = ip3Var.d;
                            vx2 context = ip3Var.e.getContext();
                            if (yx2Var.d(context)) {
                                yx2Var.c(context, this);
                                return;
                            }
                            i54 a = stb.a();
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
                                sle.a(this, ix2Var, true);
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
                    sle.a(this, ix2Var, z);
                    return;
                }
                wtb.i("Already resumed");
                return;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = xa1Var;
        }
    }

    public Throwable p(tw5 tw5Var) {
        return tw5Var.getCancellationException();
    }

    public final Object q() {
        fw5 fw5Var;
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
                    if (!(r instanceof hq2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (fw5Var = (fw5) this.e.get(og5.c)) != null && !fw5Var.isActive()) {
                            CancellationException cancellationException = fw5Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((hq2) r).a;
                }
                wtb.i("Already suspended");
                return null;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((op3) unsafe.getObjectVolatile(xa1Var, h)) == null) {
                    xa1Var.t();
                }
                if (w) {
                    xa1Var.z();
                }
                return ey2.a;
            }
            this = xa1Var;
        }
    }

    public final Object r() {
        return ex.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = rg9.a(obj);
        if (a != null) {
            obj = new hq2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        op3 t = t();
        if (t != null && !(r() instanceof no7)) {
            t.dispose();
            ex.a.putObjectVolatile(this, h, mo7.a);
        }
    }

    public final op3 t() {
        fw5 fw5Var = (fw5) this.e.get(og5.c);
        if (fw5Var == null) {
            return null;
        }
        op3 c = dte.c(fw5Var, true, new eh2(this));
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
        sb.append(u93.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof no7) {
            str = "Active";
        } else if (r instanceof za1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(u93.a(this));
        return sb.toString();
    }

    public final void u(rs4 rs4Var) {
        v(new sa1(rs4Var, (byte) 1));
    }

    public final void v(defpackage.no7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa1.v(no7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (ex.a.getObjectVolatile((ip3) this.d, ip3.n) != null) {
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
