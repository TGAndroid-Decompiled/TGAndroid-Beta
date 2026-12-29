package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class w26 implements i26, vi2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = ny.a;
        b = unsafe.objectFieldOffset(w26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(w26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public w26(boolean z) {
        w54 w54Var;
        if (z) {
            w54Var = ogg.g;
        } else {
            w54Var = ogg.f;
        }
        this._state$volatile = w54Var;
    }

    public static ti2 E(ml6 ml6Var) {
        while (ml6Var.i()) {
            ml6Var = ml6Var.h();
        }
        while (true) {
            ml6Var = ml6Var.g();
            if (!ml6Var.i()) {
                if (ml6Var instanceof ti2) {
                    return (ti2) ml6Var;
                }
                if (ml6Var instanceof kw7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof p26) {
            p26 p26Var = (p26) obj;
            if (p26Var.d()) {
                return "Cancelling";
            }
            if (p26Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof zv5) {
            if (((zv5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof vr2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(w26 w26Var, Throwable th) {
        CancellationException cancellationException;
        w26Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new j26(w26Var.l(), th, w26Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof qm0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ogg.a) {
                return false;
            }
            if (N == ogg.b) {
                return true;
            }
        } while (N == ogg.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        vr2 vr2Var;
        do {
            N = N(v(), obj);
            if (N == ogg.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof vr2) {
                    vr2Var = (vr2) obj;
                } else {
                    vr2Var = null;
                }
                if (vr2Var != null) {
                    th = vr2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == ogg.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(kw7 kw7Var, Throwable th) {
        kw7Var.c(new fe6(4), 4);
        Object f = kw7Var.f();
        f.getClass();
        ml6 ml6Var = (ml6) f;
        ?? r1 = 0;
        while (!ml6Var.equals(kw7Var)) {
            if ((ml6Var instanceof m26) && ((m26) ml6Var).k()) {
                try {
                    ((m26) ml6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        unh.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + ml6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            ml6Var = ml6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(w54 w54Var) {
        yv5 yv5Var;
        ?? ml6Var = new ml6();
        if (w54Var.a) {
            yv5Var = ml6Var;
        } else {
            yv5Var = new yv5(ml6Var);
        }
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            w26 w26Var = this;
            w54 w54Var2 = w54Var;
            if (unsafe.compareAndSwapObject(w26Var, j, w54Var2, yv5Var) || unsafe.getObjectVolatile(w26Var, j) != w54Var2) {
                return;
            }
            this = w26Var;
            w54Var = w54Var2;
        }
    }

    public final void J(m26 m26Var) {
        m26 m26Var2;
        w26 w26Var;
        ml6 ml6Var = new ml6();
        Unsafe unsafe = ny.a;
        unsafe.putObjectVolatile(ml6Var, ml6.b, m26Var);
        long j = ml6.a;
        unsafe.putObjectVolatile(ml6Var, j, m26Var);
        loop0: while (true) {
            if (m26Var.f() != m26Var) {
                m26Var2 = m26Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                m26Var2 = m26Var;
                if (unsafe2.compareAndSwapObject(m26Var2, ml6.a, m26Var, ml6Var)) {
                    ml6Var.e(m26Var2);
                    break loop0;
                }
                w26Var = this;
                m26Var = m26Var2;
                if (unsafe2.getObjectVolatile(m26Var2, j) != m26Var2) {
                    break;
                }
                this = w26Var;
            }
            this = w26Var;
        }
        ml6 g = m26Var2.g();
        while (true) {
            Unsafe unsafe3 = ny.a;
            long j2 = b;
            w26 w26Var2 = this;
            if (unsafe3.compareAndSwapObject(w26Var2, j2, m26Var2, g) || unsafe3.getObjectVolatile(w26Var2, j2) != m26Var2) {
                return;
            }
            this = w26Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof w54;
        long j = b;
        if (z) {
            if (((w54) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                w26 w26Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(w26Var, b, obj2, ogg.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(w26Var, j) == obj2) {
                    this = w26Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            w26 w26Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof yv5) {
                kw7 kw7Var = ((yv5) obj3).a;
                do {
                    w26 w26Var3 = w26Var2;
                    unsafe = ny.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(w26Var3, b, obj4, kw7Var);
                    w26Var2 = w26Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(w26Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        aw5 aw5Var;
        p26 p26Var;
        vr2 vr2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof zv5)) {
            return ogg.a;
        }
        if (((obj instanceof w54) || (obj instanceof m26)) && !(obj instanceof ti2) && !(obj2 instanceof vr2)) {
            zv5 zv5Var = (zv5) obj;
            if (obj2 instanceof zv5) {
                aw5Var = new aw5((zv5) obj2);
            } else {
                aw5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                long j2 = b;
                w26 w26Var = this;
                if (unsafe2.compareAndSwapObject(w26Var, j2, zv5Var, aw5Var)) {
                    w26Var.G(obj2);
                    w26Var.n(zv5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(w26Var, j2) != zv5Var) {
                    return ogg.c;
                } else {
                    this = w26Var;
                }
            }
        } else {
            w26 w26Var2 = this;
            zv5 zv5Var2 = (zv5) obj;
            kw7 u = w26Var2.u(zv5Var2);
            if (u == null) {
                return ogg.c;
            }
            Throwable th = null;
            if (zv5Var2 instanceof p26) {
                p26Var = (p26) zv5Var2;
            } else {
                p26Var = null;
            }
            if (p26Var == null) {
                p26Var = new p26(u, null);
            }
            p26 p26Var2 = p26Var;
            synchronized (p26Var2) {
                if (p26Var2.e()) {
                    return ogg.a;
                }
                ny.a.putIntVolatile(p26Var2, p26.c, 1);
                if (p26Var2 != zv5Var2) {
                    do {
                        unsafe = ny.a;
                        j = b;
                        w26 w26Var3 = w26Var2;
                        w26Var2 = w26Var3;
                        if (!unsafe.compareAndSwapObject(w26Var3, j, zv5Var2, p26Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(w26Var2, j) == zv5Var2);
                    return ogg.c;
                }
                boolean d = p26Var2.d();
                if (obj2 instanceof vr2) {
                    vr2Var = (vr2) obj2;
                } else {
                    vr2Var = null;
                }
                if (vr2Var != null) {
                    p26Var2.a(vr2Var.a);
                }
                Throwable c2 = p26Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    w26Var2.F(u, th);
                }
                ti2 E = E(u);
                if (E != null && w26Var2.O(p26Var2, E, obj2)) {
                    return ogg.b;
                }
                u.c(new fe6(2), 2);
                ti2 E2 = E(u);
                if (E2 != null && w26Var2.O(p26Var2, E2, obj2)) {
                    return ogg.b;
                }
                return w26Var2.p(p26Var2, obj2);
            }
        }
    }

    public final boolean O(p26 p26Var, ti2 ti2Var, Object obj) {
        while (mth.c(ti2Var.e, false, new o26(this, p26Var, ti2Var, obj)) == lw7.a) {
            ti2Var = E(ti2Var);
            if (ti2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final si2 attachChild(vi2 vi2Var) {
        w26 w26Var;
        vr2 vr2Var;
        vr2 vr2Var2;
        ti2 ti2Var = new ti2(vi2Var);
        ti2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof w54) {
                w54 w54Var = (w54) v;
                if (w54Var.a) {
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j = b;
                        w26Var = this;
                        if (unsafe.compareAndSwapObject(w26Var, j, v, ti2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(w26Var, j) == v) {
                            this = w26Var;
                        }
                    }
                } else {
                    w26Var = this;
                    w26Var.I(w54Var);
                }
                this = w26Var;
            } else {
                w26Var = this;
                boolean z = v instanceof zv5;
                lw7 lw7Var = lw7.a;
                Throwable th = null;
                if (z) {
                    kw7 b2 = ((zv5) v).b();
                    if (b2 == null) {
                        w26Var.J((m26) v);
                        this = w26Var;
                    } else if (!b2.c(ti2Var, 7)) {
                        boolean c2 = b2.c(ti2Var, 3);
                        Object v2 = w26Var.v();
                        if (v2 instanceof p26) {
                            th = ((p26) v2).c();
                        } else {
                            if (v2 instanceof vr2) {
                                vr2Var2 = (vr2) v2;
                            } else {
                                vr2Var2 = null;
                            }
                            if (vr2Var2 != null) {
                                th = vr2Var2.a;
                            }
                        }
                        ti2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return lw7Var;
                    }
                } else {
                    Object v3 = w26Var.v();
                    if (v3 instanceof vr2) {
                        vr2Var = (vr2) v3;
                    } else {
                        vr2Var = null;
                    }
                    if (vr2Var != null) {
                        th = vr2Var.a;
                    }
                    ti2Var.l(th);
                    return lw7Var;
                }
            }
        }
        return ti2Var;
    }

    public final Object await(wy2 wy2Var) {
        return h(wy2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new j26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, lx4 lx4Var) {
        return lx4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return ghh.a(this, iz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof p26) {
            Throwable c2 = ((p26) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new j26(concat, c2, this);
                }
                return cancellationException;
            }
            wa5.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof zv5)) {
            if (v instanceof vr2) {
                return M(this, ((vr2) v).a);
            }
            return new j26(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            wa5.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final cia getChildren() {
        return new lia(new s26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        vr2 vr2Var;
        Object v = v();
        if (!(v instanceof zv5)) {
            if (v instanceof vr2) {
                vr2Var = (vr2) v;
            } else {
                vr2Var = null;
            }
            if (vr2Var == null) {
                return null;
            }
            return vr2Var.a;
        }
        rfe.b("This job has not completed yet");
        return null;
    }

    @Override
    public final iz2 getKey() {
        return lo7.b;
    }

    public final Object h(wy2 wy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof zv5)) {
                if (!(v instanceof vr2)) {
                    return ogg.a(v);
                }
                throw ((vr2) v).a;
            }
        } while (K(v) < 0);
        n26 n26Var = new n26(ish.a(wy2Var), this);
        n26Var.s();
        n26Var.v(new hc1(mth.c(this, true, new io9(n26Var)), (byte) 2));
        return n26Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w26.i(java.lang.Object):boolean");
    }

    @Override
    public final us3 invokeOnCompletion(boolean z, boolean z2, xw4 xw4Var) {
        m26 o06Var;
        if (z) {
            o06Var = new n06(xw4Var);
        } else {
            o06Var = new o06(xw4Var);
        }
        return z(z2, o06Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof zv5) && ((zv5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof vr2)) {
            if (!(v instanceof p26) || !((p26) v).d()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override
    public final Object join(wy2 wy2Var) {
        Object v;
        a8f a8fVar;
        do {
            v = v();
            boolean z = v instanceof zv5;
            a8fVar = a8f.a;
            if (!z) {
                mth.a(wy2Var.getContext());
                return a8fVar;
            }
        } while (K(v) < 0);
        mc1 mc1Var = new mc1(1, ish.a(wy2Var));
        mc1Var.s();
        mc1Var.v(new hc1(mth.c(this, true, new jo9(mc1Var)), (byte) 2));
        Object q = mc1Var.q();
        sz2 sz2Var = sz2.a;
        if (q != sz2Var) {
            q = a8fVar;
        }
        if (q == sz2Var) {
            return q;
        }
        return a8fVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            si2 si2Var = (si2) ny.a.getObjectVolatile(this, a);
            if (si2Var != null && si2Var != lw7.a) {
                if (!si2Var.a(th) && !z) {
                    return false;
                }
                return true;
            }
            return z;
        }
        return true;
    }

    public String l() {
        return "Job was cancelled";
    }

    public boolean m(Throwable th) {
        if (!(th instanceof CancellationException)) {
            if (i(th) && s()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        return ghh.b(this, iz2Var);
    }

    public final void n(zv5 zv5Var, Object obj) {
        vr2 vr2Var;
        Throwable th;
        Unsafe unsafe = ny.a;
        long j = a;
        si2 si2Var = (si2) unsafe.getObjectVolatile((Object) this, j);
        if (si2Var != null) {
            si2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, lw7.a);
        }
        ?? r1 = 0;
        if (obj instanceof vr2) {
            vr2Var = (vr2) obj;
        } else {
            vr2Var = null;
        }
        if (vr2Var != null) {
            th = vr2Var.a;
        } else {
            th = null;
        }
        if (zv5Var instanceof m26) {
            try {
                ((m26) zv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + zv5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        kw7 b2 = zv5Var.b();
        if (b2 != null) {
            b2.c(new fe6(1), 1);
            Object f = b2.f();
            f.getClass();
            ml6 ml6Var = (ml6) f;
            while (!ml6Var.equals(b2)) {
                if (ml6Var instanceof m26) {
                    try {
                        ((m26) ml6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            unh.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + ml6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                ml6Var = ml6Var.g();
                r1 = r1;
            }
            if (r1 != 0) {
                x(r1);
            }
        }
    }

    public final Throwable o(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        w26 w26Var = (w26) obj;
        Object v = w26Var.v();
        CancellationException cancellationException = null;
        if (v instanceof p26) {
            th = ((p26) v).c();
        } else if (v instanceof vr2) {
            th = ((vr2) v).a;
        } else if (!(v instanceof zv5)) {
            th = null;
        } else {
            wa5.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new j26("Parent job is ".concat(L(v)), th, w26Var);
        }
        return cancellationException;
    }

    public final Object p(p26 p26Var, Object obj) {
        vr2 vr2Var;
        p26 p26Var2;
        Throwable th;
        Throwable r;
        aw5 aw5Var;
        w26 w26Var;
        p26 p26Var3;
        Throwable th2 = null;
        if (obj instanceof vr2) {
            vr2Var = (vr2) obj;
        } else {
            vr2Var = null;
        }
        if (vr2Var != null) {
            th2 = vr2Var.a;
        }
        synchronized (p26Var) {
            try {
                p26Var.d();
                ArrayList f = p26Var.f(th2);
                r = r(p26Var, f);
                if (r != null) {
                    try {
                        if (f.size() > 1) {
                            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f.size()));
                            int size = f.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = f.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != r && th3 != r && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                                    unh.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        p26Var2 = p26Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                p26Var2 = p26Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new vr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ny.a.compareAndSwapInt((vr2) obj, vr2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof zv5) {
            aw5Var = new aw5((zv5) obj);
        } else {
            aw5Var = obj;
        }
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            w26Var = this;
            p26Var3 = p26Var;
            if (unsafe.compareAndSwapObject(w26Var, j, p26Var3, aw5Var) || unsafe.getObjectVolatile(w26Var, j) != p26Var3) {
                break;
            }
            this = w26Var;
            p26Var = p26Var3;
        }
        w26Var.n(p26Var3, obj);
        return obj;
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return ghh.c(this, jz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof zv5)) {
            if (!(v instanceof vr2)) {
                return ogg.a(v);
            }
            throw ((vr2) v).a;
        }
        rfe.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(p26 p26Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!p26Var.d()) {
                return null;
            }
            return new j26(l(), null, this);
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                obj = arrayList.get(i2);
                i2++;
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof tqe) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof tqe)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean s() {
        return true;
    }

    @Override
    public final boolean start() {
        int K;
        do {
            K = K(v());
            if (K == 0) {
                return false;
            }
        } while (K != 1);
        return true;
    }

    public boolean t() {
        return this instanceof sr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + mb3.a(this);
    }

    public final kw7 u(zv5 zv5Var) {
        kw7 b2 = zv5Var.b();
        if (b2 == null) {
            if (zv5Var instanceof w54) {
                return new ml6();
            }
            if (zv5Var instanceof m26) {
                J((m26) zv5Var);
                return null;
            }
            wa5.j(zv5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return ny.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(i26 i26Var) {
        long j = a;
        lw7 lw7Var = lw7.a;
        if (i26Var == null) {
            ny.a.putObjectVolatile(this, j, lw7Var);
            return;
        }
        i26Var.start();
        si2 attachChild = i26Var.attachChild(this);
        Unsafe unsafe = ny.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof zv5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, lw7Var);
        }
    }

    public final defpackage.us3 z(boolean r7, defpackage.m26 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w26.z(boolean, m26):us3");
    }

    @Override
    public final us3 invokeOnCompletion(xw4 xw4Var) {
        return z(true, new o06(xw4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(wr2 wr2Var) {
        throw wr2Var;
    }
}
