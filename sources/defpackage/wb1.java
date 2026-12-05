package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class wb1 extends cr3 implements ub1, tz2, gwc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final wy2 d;
    public final jz2 e;

    static {
        Unsafe unsafe = rx.a;
        f = unsafe.objectFieldOffset(wb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(wb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(wb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public wb1(int i, wy2 wy2Var) {
        super(i);
        this.d = wy2Var;
        this.e = wy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = i9.a;
    }

    public static Object D(at7 at7Var, Object obj, int i, lv4 lv4Var) {
        sb1 sb1Var;
        if (obj instanceof pr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (lv4Var == null && !(at7Var instanceof sb1)) {
            return obj;
        }
        if (at7Var instanceof sb1) {
            sb1Var = (sb1) at7Var;
        } else {
            sb1Var = null;
        }
        return new nr2(obj, sb1Var, lv4Var, (CancellationException) null, 16);
    }

    public static void x(at7 at7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + at7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, lv4 lv4Var) {
        B(obj, this.c, lv4Var);
    }

    public final void B(Object obj, int i, lv4 lv4Var) {
        wb1 wb1Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof at7) {
                Object D = D((at7) objectVolatile, obj, i, lv4Var);
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    wb1Var = this;
                    if (unsafe2.compareAndSwapObject(wb1Var, n, objectVolatile, D)) {
                        if (!wb1Var.w()) {
                            wb1Var.n();
                        }
                        wb1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(wb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = wb1Var;
                    }
                }
            } else {
                wb1 wb1Var2 = this;
                if (objectVolatile instanceof yb1) {
                    yb1 yb1Var = (yb1) objectVolatile;
                    if (unsafe.compareAndSwapInt(yb1Var, yb1.c, 0, 1)) {
                        if (lv4Var != null) {
                            wb1Var2.k(lv4Var, yb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ea5.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = wb1Var;
        }
    }

    public final void C(mz2 mz2Var) {
        ar3 ar3Var;
        mz2 mz2Var2;
        int i;
        wy2 wy2Var = this.d;
        if (wy2Var instanceof ar3) {
            ar3Var = (ar3) wy2Var;
        } else {
            ar3Var = null;
        }
        if (ar3Var != null) {
            mz2Var2 = ar3Var.d;
        } else {
            mz2Var2 = null;
        }
        if (mz2Var2 == mz2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(vgc.a, i, null);
    }

    public final ct8 E(Object obj, lv4 lv4Var) {
        wb1 wb1Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof at7) {
                Object D = D((at7) objectVolatile, obj, this.c, lv4Var);
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    wb1Var = this;
                    if (unsafe2.compareAndSwapObject(wb1Var, n, objectVolatile, D)) {
                        boolean w = wb1Var.w();
                        ct8 ct8Var = m73.a;
                        if (!w) {
                            wb1Var.n();
                        }
                        return ct8Var;
                    } else if (unsafe2.getObjectVolatile(wb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = wb1Var;
                    }
                }
            } else {
                return null;
            }
            this = wb1Var;
        }
    }

    @Override
    public final void a(a6a a6aVar, int i) {
        while (true) {
            Unsafe unsafe = rx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                wb1 wb1Var = this;
                if (unsafe.compareAndSwapInt(wb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    wb1Var.v(a6aVar);
                    return;
                }
                this = wb1Var;
            } else {
                xob.c("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final ct8 b(Object obj, lv4 lv4Var) {
        return E(obj, lv4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        wb1 wb1Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof at7)) {
                if (!(objectVolatile instanceof pr2)) {
                    if (objectVolatile instanceof nr2) {
                        nr2 nr2Var = (nr2) objectVolatile;
                        if (nr2Var.e == null) {
                            nr2 a = nr2.a(nr2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = rx.a;
                                wb1 wb1Var2 = this;
                                if (unsafe2.compareAndSwapObject(wb1Var2, n, objectVolatile, a)) {
                                    sb1 sb1Var = nr2Var.b;
                                    if (sb1Var != null) {
                                        wb1Var2.j(sb1Var, cancellationException);
                                    }
                                    lv4 lv4Var = nr2Var.c;
                                    if (lv4Var != null) {
                                        wb1Var2.k(lv4Var, cancellationException, nr2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(wb1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    wb1Var = wb1Var2;
                                    break;
                                } else {
                                    this = wb1Var2;
                                }
                            }
                        } else {
                            xob.c("Must be called at most once");
                            return;
                        }
                    } else {
                        wb1 wb1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        nr2 nr2Var2 = new nr2(objectVolatile, (sb1) null, (lv4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            nr2 nr2Var3 = nr2Var2;
                            Unsafe unsafe3 = rx.a;
                            wb1Var = wb1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(wb1Var, n, objectVolatile, nr2Var3);
                            nr2Var2 = nr2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(wb1Var, j) != objectVolatile) {
                                break;
                            }
                            wb1Var3 = wb1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = wb1Var;
                } else {
                    return;
                }
            } else {
                xob.c("Not completed");
                return;
            }
        }
    }

    @Override
    public final wy2 d() {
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
        if (obj instanceof nr2) {
            return ((nr2) obj).a;
        }
        return obj;
    }

    @Override
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.d;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override
    public final jz2 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(sb1 sb1Var, Throwable th) {
        try {
            sb1Var.a(th);
        } catch (Throwable th2) {
            ome.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(lv4 lv4Var, Throwable th, Object obj) {
        jz2 jz2Var = this.e;
        try {
            lv4Var.a(th, obj, jz2Var);
        } catch (Throwable th2) {
            ome.a(jz2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(a6a a6aVar, Throwable th) {
        jz2 jz2Var = this.e;
        int intVolatile = rx.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                a6aVar.h(intVolatile, jz2Var);
                return;
            } catch (Throwable th2) {
                ome.a(jz2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        xob.c("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        wb1 wb1Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof at7)) {
                return false;
            }
            if ((objectVolatile instanceof sb1) || (objectVolatile instanceof a6a)) {
                z = true;
            }
            yb1 yb1Var = new yb1(this, th, z);
            while (true) {
                Unsafe unsafe2 = rx.a;
                wb1Var = this;
                if (unsafe2.compareAndSwapObject(wb1Var, n, objectVolatile, yb1Var)) {
                    at7 at7Var = (at7) objectVolatile;
                    if (at7Var instanceof sb1) {
                        wb1Var.j((sb1) objectVolatile, th);
                    } else if (at7Var instanceof a6a) {
                        wb1Var.l((a6a) objectVolatile, th);
                    }
                    if (!wb1Var.w()) {
                        wb1Var.n();
                    }
                    wb1Var.o(wb1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(wb1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = wb1Var;
                }
            }
            this = wb1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = rx.a;
        long j = h;
        gr3 gr3Var = (gr3) unsafe.getObjectVolatile(this, j);
        if (gr3Var == null) {
            return;
        }
        gr3Var.dispose();
        unsafe.putObjectVolatile(this, j, zs7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = rx.a;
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
                    wy2 wy2Var = this.d;
                    if (!z && (wy2Var instanceof ar3)) {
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
                            ar3 ar3Var = (ar3) wy2Var;
                            mz2 mz2Var = ar3Var.d;
                            jz2 context = ar3Var.e.getContext();
                            if (mz2Var.d(context)) {
                                mz2Var.c(context, this);
                                return;
                            }
                            a74 a = qyb.a();
                            if (a.c >= 4294967296L) {
                                xs xsVar = a.e;
                                if (xsVar == null) {
                                    xsVar = new xs();
                                    a.e = xsVar;
                                }
                                xsVar.addLast(this);
                                return;
                            }
                            a.g(true);
                            try {
                                ire.a(this, wy2Var, true);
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
                    ire.a(this, wy2Var, z);
                    return;
                }
                xob.c("Already resumed");
                return;
            }
            wb1 wb1Var = this;
            if (unsafe.compareAndSwapInt(wb1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = wb1Var;
        }
    }

    public Throwable p(a06 a06Var) {
        return a06Var.getCancellationException();
    }

    public final Object q() {
        mz5 mz5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = rx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof pr2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (mz5Var = (mz5) this.e.get(tj5.c)) != null && !mz5Var.isActive()) {
                            CancellationException cancellationException = mz5Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((pr2) r).a;
                }
                xob.c("Already suspended");
                return null;
            }
            wb1 wb1Var = this;
            if (unsafe.compareAndSwapInt(wb1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((gr3) unsafe.getObjectVolatile(wb1Var, h)) == null) {
                    wb1Var.t();
                }
                if (w) {
                    wb1Var.z();
                }
                return sz2.a;
            }
            this = wb1Var;
        }
    }

    public final Object r() {
        return rx.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = yk9.a(obj);
        if (a != null) {
            obj = new pr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        gr3 t = t();
        if (t != null && !(r() instanceof at7)) {
            t.dispose();
            rx.a.putObjectVolatile(this, h, zs7.a);
        }
    }

    public final gr3 t() {
        mz5 mz5Var = (mz5) this.e.get(tj5.c);
        if (mz5Var == null) {
            return null;
        }
        gr3 c = tye.c(mz5Var, true, new li2(this));
        while (true) {
            Unsafe unsafe = rx.a;
            long j = h;
            wb1 wb1Var = this;
            if (unsafe.compareAndSwapObject(wb1Var, j, (Object) null, c) || unsafe.getObjectVolatile(wb1Var, j) != null) {
                break;
            }
            this = wb1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(kb3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof at7) {
            str = "Active";
        } else if (r instanceof yb1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(kb3.a(this));
        return sb.toString();
    }

    public final void u(vu4 vu4Var) {
        v(new rb1(vu4Var, (byte) 1));
    }

    public final void v(defpackage.at7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb1.v(at7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (rx.a.getObjectVolatile((ar3) this.d, ar3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb1.z():void");
    }
}
