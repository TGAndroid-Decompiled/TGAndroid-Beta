package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class zd1 extends wv3 implements xd1, u23, zbd {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final x13 d;
    public final k23 e;

    static {
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(zd1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(zd1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(zd1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public zd1(int i, x13 x13Var) {
        super(i);
        this.d = x13Var;
        this.e = x13Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(q28 q28Var, Object obj, int i, s15 s15Var) {
        vd1 vd1Var;
        if (obj instanceof ru2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (s15Var == null && !(q28Var instanceof vd1)) {
            return obj;
        }
        if (q28Var instanceof vd1) {
            vd1Var = (vd1) q28Var;
        } else {
            vd1Var = null;
        }
        return new pu2(obj, vd1Var, s15Var, (CancellationException) null, 16);
    }

    public static void x(q28 q28Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + q28Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, s15 s15Var) {
        B(obj, this.c, s15Var);
    }

    public final void B(Object obj, int i, s15 s15Var) {
        zd1 zd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof q28) {
                Object D = D((q28) objectVolatile, obj, i, s15Var);
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    zd1Var = this;
                    if (unsafe2.compareAndSwapObject(zd1Var, n, objectVolatile, D)) {
                        if (!zd1Var.w()) {
                            zd1Var.n();
                        }
                        zd1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(zd1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = zd1Var;
                    }
                }
            } else {
                zd1 zd1Var2 = this;
                if (objectVolatile instanceof be1) {
                    be1 be1Var = (be1) objectVolatile;
                    if (unsafe.compareAndSwapInt(be1Var, be1.c, 0, 1)) {
                        if (s15Var != null) {
                            zd1Var2.k(s15Var, be1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ff5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = zd1Var;
        }
    }

    public final void C(n23 n23Var) {
        uv3 uv3Var;
        n23 n23Var2;
        int i;
        x13 x13Var = this.d;
        if (x13Var instanceof uv3) {
            uv3Var = (uv3) x13Var;
        } else {
            uv3Var = null;
        }
        if (uv3Var != null) {
            n23Var2 = uv3Var.d;
        } else {
            n23Var2 = null;
        }
        if (n23Var2 == n23Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(nuc.a, i, null);
    }

    public final e36 E(Object obj, s15 s15Var) {
        zd1 zd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof q28) {
                Object D = D((q28) objectVolatile, obj, this.c, s15Var);
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    zd1Var = this;
                    if (unsafe2.compareAndSwapObject(zd1Var, n, objectVolatile, D)) {
                        boolean w = zd1Var.w();
                        e36 e36Var = pa3.a;
                        if (!w) {
                            zd1Var.n();
                        }
                        return e36Var;
                    } else if (unsafe2.getObjectVolatile(zd1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = zd1Var;
                    }
                }
            } else {
                return null;
            }
            this = zd1Var;
        }
    }

    @Override
    public final void a(rha rhaVar, int i) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                zd1 zd1Var = this;
                if (unsafe.compareAndSwapInt(zd1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    zd1Var.v(rhaVar);
                    return;
                }
                this = zd1Var;
            } else {
                w5c.h("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final e36 b(Object obj, s15 s15Var) {
        return E(obj, s15Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        zd1 zd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof q28)) {
                if (!(objectVolatile instanceof ru2)) {
                    if (objectVolatile instanceof pu2) {
                        pu2 pu2Var = (pu2) objectVolatile;
                        if (pu2Var.e == null) {
                            pu2 a = pu2.a(pu2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = ez.a;
                                zd1 zd1Var2 = this;
                                if (unsafe2.compareAndSwapObject(zd1Var2, n, objectVolatile, a)) {
                                    vd1 vd1Var = pu2Var.b;
                                    if (vd1Var != null) {
                                        zd1Var2.j(vd1Var, cancellationException);
                                    }
                                    s15 s15Var = pu2Var.c;
                                    if (s15Var != null) {
                                        zd1Var2.k(s15Var, cancellationException, pu2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(zd1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    zd1Var = zd1Var2;
                                    break;
                                } else {
                                    this = zd1Var2;
                                }
                            }
                        } else {
                            w5c.h("Must be called at most once");
                            return;
                        }
                    } else {
                        zd1 zd1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        pu2 pu2Var2 = new pu2(objectVolatile, (vd1) null, (s15) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            pu2 pu2Var3 = pu2Var2;
                            Unsafe unsafe3 = ez.a;
                            zd1Var = zd1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(zd1Var, n, objectVolatile, pu2Var3);
                            pu2Var2 = pu2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(zd1Var, j) != objectVolatile) {
                                break;
                            }
                            zd1Var3 = zd1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = zd1Var;
                } else {
                    return;
                }
            } else {
                w5c.h("Not completed");
                return;
            }
        }
    }

    @Override
    public final x13 d() {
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
        if (obj instanceof pu2) {
            return ((pu2) obj).a;
        }
        return obj;
    }

    @Override
    public final u23 getCallerFrame() {
        x13 x13Var = this.d;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }

    @Override
    public final k23 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(vd1 vd1Var, Throwable th) {
        try {
            vd1Var.a(th);
        } catch (Throwable th2) {
            q3f.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(s15 s15Var, Throwable th, Object obj) {
        k23 k23Var = this.e;
        try {
            s15Var.a(th, obj, k23Var);
        } catch (Throwable th2) {
            q3f.a(k23Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(rha rhaVar, Throwable th) {
        k23 k23Var = this.e;
        int intVolatile = ez.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                rhaVar.h(intVolatile, k23Var);
                return;
            } catch (Throwable th2) {
                q3f.a(k23Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        w5c.h("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        zd1 zd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof q28)) {
                return false;
            }
            if ((objectVolatile instanceof vd1) || (objectVolatile instanceof rha)) {
                z = true;
            }
            be1 be1Var = new be1(this, th, z);
            while (true) {
                Unsafe unsafe2 = ez.a;
                zd1Var = this;
                if (unsafe2.compareAndSwapObject(zd1Var, n, objectVolatile, be1Var)) {
                    q28 q28Var = (q28) objectVolatile;
                    if (q28Var instanceof vd1) {
                        zd1Var.j((vd1) objectVolatile, th);
                    } else if (q28Var instanceof rha) {
                        zd1Var.l((rha) objectVolatile, th);
                    }
                    if (!zd1Var.w()) {
                        zd1Var.n();
                    }
                    zd1Var.o(zd1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(zd1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = zd1Var;
                }
            }
            this = zd1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ez.a;
        long j = h;
        aw3 aw3Var = (aw3) unsafe.getObjectVolatile(this, j);
        if (aw3Var == null) {
            return;
        }
        aw3Var.dispose();
        unsafe.putObjectVolatile(this, j, p28.a);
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
                    x13 x13Var = this.d;
                    if (!z && (x13Var instanceof uv3)) {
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
                            uv3 uv3Var = (uv3) x13Var;
                            n23 n23Var = uv3Var.d;
                            k23 context = uv3Var.e.getContext();
                            if (n23Var.e(context)) {
                                n23Var.d(context, this);
                                return;
                            }
                            bc4 a = vbc.a();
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
                                o7f.a(this, x13Var, true);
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
                    o7f.a(this, x13Var, z);
                    return;
                }
                w5c.h("Already resumed");
                return;
            }
            zd1 zd1Var = this;
            if (unsafe.compareAndSwapInt(zd1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = zd1Var;
        }
    }

    public Throwable p(v86 v86Var) {
        return v86Var.getCancellationException();
    }

    public final Object q() {
        h86 h86Var;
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
                    if (!(r instanceof ru2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (h86Var = (h86) this.e.get(nu7.b)) != null && !h86Var.isActive()) {
                            CancellationException cancellationException = h86Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((ru2) r).a;
                }
                w5c.h("Already suspended");
                return null;
            }
            zd1 zd1Var = this;
            if (unsafe.compareAndSwapInt(zd1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((aw3) unsafe.getObjectVolatile(zd1Var, h)) == null) {
                    zd1Var.t();
                }
                if (w) {
                    zd1Var.z();
                }
                return t23.a;
            }
            this = zd1Var;
        }
    }

    public final Object r() {
        return ez.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = uv9.a(obj);
        if (a != null) {
            obj = new ru2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        aw3 t = t();
        if (t != null && !(r() instanceof q28)) {
            t.dispose();
            ez.a.putObjectVolatile(this, h, p28.a);
        }
    }

    public final aw3 t() {
        h86 h86Var = (h86) this.e.get(nu7.b);
        if (h86Var == null) {
            return null;
        }
        aw3 c = qff.c(h86Var, true, new ml2(this));
        while (true) {
            Unsafe unsafe = ez.a;
            long j = h;
            zd1 zd1Var = this;
            if (unsafe.compareAndSwapObject(zd1Var, j, (Object) null, c) || unsafe.getObjectVolatile(zd1Var, j) != null) {
                break;
            }
            this = zd1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(qe3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof q28) {
            str = "Active";
        } else if (r instanceof be1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(qe3.a(this));
        return sb.toString();
    }

    public final void u(c15 c15Var) {
        v(new ud1(c15Var, (byte) 1));
    }

    public final void v(defpackage.q28 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd1.v(q28):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (ez.a.getObjectVolatile((uv3) this.d, uv3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd1.z():void");
    }
}
