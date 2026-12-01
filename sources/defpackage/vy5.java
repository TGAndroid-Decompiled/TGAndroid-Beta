package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class vy5 implements hy5, ci2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = dx.a;
        b = unsafe.objectFieldOffset(vy5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(vy5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public vy5(boolean z) {
        z34 z34Var;
        if (z) {
            z34Var = vkd.g;
        } else {
            z34Var = vkd.f;
        }
        this._state$volatile = z34Var;
    }

    public static ai2 E(ch6 ch6Var) {
        while (ch6Var.i()) {
            ch6Var = ch6Var.h();
        }
        while (true) {
            ch6Var = ch6Var.g();
            if (!ch6Var.i()) {
                if (ch6Var instanceof ai2) {
                    return (ai2) ch6Var;
                }
                if (ch6Var instanceof uq7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof oy5) {
            oy5 oy5Var = (oy5) obj;
            if (oy5Var.d()) {
                return "Cancelling";
            }
            if (oy5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof hs5) {
            if (((hs5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof br2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(vy5 vy5Var, Throwable th) {
        CancellationException cancellationException;
        vy5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new iy5(vy5Var.l(), th, vy5Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof al0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == vkd.a) {
                return false;
            }
            if (N == vkd.b) {
                return true;
            }
        } while (N == vkd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        br2 br2Var;
        do {
            N = N(v(), obj);
            if (N == vkd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof br2) {
                    br2Var = (br2) obj;
                } else {
                    br2Var = null;
                }
                if (br2Var != null) {
                    th = br2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == vkd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(uq7 uq7Var, Throwable th) {
        uq7Var.c(new ka6(4), 4);
        Object f = uq7Var.f();
        f.getClass();
        ch6 ch6Var = (ch6) f;
        ?? r1 = 0;
        while (!ch6Var.equals(uq7Var)) {
            if ((ch6Var instanceof ly5) && ((ly5) ch6Var).k()) {
                try {
                    ((ly5) ch6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        hqe.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + ch6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            ch6Var = ch6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(z34 z34Var) {
        gs5 gs5Var;
        ?? ch6Var = new ch6();
        if (z34Var.a) {
            gs5Var = ch6Var;
        } else {
            gs5Var = new gs5(ch6Var);
        }
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            vy5 vy5Var = this;
            z34 z34Var2 = z34Var;
            if (unsafe.compareAndSwapObject(vy5Var, j, z34Var2, gs5Var) || unsafe.getObjectVolatile(vy5Var, j) != z34Var2) {
                return;
            }
            this = vy5Var;
            z34Var = z34Var2;
        }
    }

    public final void J(ly5 ly5Var) {
        ly5 ly5Var2;
        vy5 vy5Var;
        ch6 ch6Var = new ch6();
        Unsafe unsafe = dx.a;
        unsafe.putObjectVolatile(ch6Var, ch6.b, ly5Var);
        long j = ch6.a;
        unsafe.putObjectVolatile(ch6Var, j, ly5Var);
        loop0: while (true) {
            if (ly5Var.f() != ly5Var) {
                ly5Var2 = ly5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                ly5Var2 = ly5Var;
                if (unsafe2.compareAndSwapObject(ly5Var2, ch6.a, ly5Var, ch6Var)) {
                    ch6Var.e(ly5Var2);
                    break loop0;
                }
                vy5Var = this;
                ly5Var = ly5Var2;
                if (unsafe2.getObjectVolatile(ly5Var2, j) != ly5Var2) {
                    break;
                }
                this = vy5Var;
            }
            this = vy5Var;
        }
        ch6 g = ly5Var2.g();
        while (true) {
            Unsafe unsafe3 = dx.a;
            long j2 = b;
            vy5 vy5Var2 = this;
            if (unsafe3.compareAndSwapObject(vy5Var2, j2, ly5Var2, g) || unsafe3.getObjectVolatile(vy5Var2, j2) != ly5Var2) {
                return;
            }
            this = vy5Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof z34;
        long j = b;
        if (z) {
            if (((z34) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                vy5 vy5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(vy5Var, b, obj2, vkd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(vy5Var, j) == obj2) {
                    this = vy5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            vy5 vy5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof gs5) {
                uq7 uq7Var = ((gs5) obj3).a;
                do {
                    vy5 vy5Var3 = vy5Var2;
                    unsafe = dx.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(vy5Var3, b, obj4, uq7Var);
                    vy5Var2 = vy5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(vy5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        is5 is5Var;
        oy5 oy5Var;
        br2 br2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof hs5)) {
            return vkd.a;
        }
        if (((obj instanceof z34) || (obj instanceof ly5)) && !(obj instanceof ai2) && !(obj2 instanceof br2)) {
            hs5 hs5Var = (hs5) obj;
            if (obj2 instanceof hs5) {
                is5Var = new is5((hs5) obj2);
            } else {
                is5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                long j2 = b;
                vy5 vy5Var = this;
                if (unsafe2.compareAndSwapObject(vy5Var, j2, hs5Var, is5Var)) {
                    vy5Var.G(obj2);
                    vy5Var.n(hs5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(vy5Var, j2) != hs5Var) {
                    return vkd.c;
                } else {
                    this = vy5Var;
                }
            }
        } else {
            vy5 vy5Var2 = this;
            hs5 hs5Var2 = (hs5) obj;
            uq7 u = vy5Var2.u(hs5Var2);
            if (u == null) {
                return vkd.c;
            }
            Throwable th = null;
            if (hs5Var2 instanceof oy5) {
                oy5Var = (oy5) hs5Var2;
            } else {
                oy5Var = null;
            }
            if (oy5Var == null) {
                oy5Var = new oy5(u, null);
            }
            oy5 oy5Var2 = oy5Var;
            synchronized (oy5Var2) {
                if (oy5Var2.e()) {
                    return vkd.a;
                }
                dx.a.putIntVolatile(oy5Var2, oy5.c, 1);
                if (oy5Var2 != hs5Var2) {
                    do {
                        unsafe = dx.a;
                        j = b;
                        vy5 vy5Var3 = vy5Var2;
                        vy5Var2 = vy5Var3;
                        if (!unsafe.compareAndSwapObject(vy5Var3, j, hs5Var2, oy5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(vy5Var2, j) == hs5Var2);
                    return vkd.c;
                }
                boolean d = oy5Var2.d();
                if (obj2 instanceof br2) {
                    br2Var = (br2) obj2;
                } else {
                    br2Var = null;
                }
                if (br2Var != null) {
                    oy5Var2.a(br2Var.a);
                }
                Throwable c2 = oy5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    vy5Var2.F(u, th);
                }
                ai2 E = E(u);
                if (E != null && vy5Var2.O(oy5Var2, E, obj2)) {
                    return vkd.b;
                }
                u.c(new ka6(2), 2);
                ai2 E2 = E(u);
                if (E2 != null && vy5Var2.O(oy5Var2, E2, obj2)) {
                    return vkd.b;
                }
                return vy5Var2.p(oy5Var2, obj2);
            }
        }
    }

    public final boolean O(oy5 oy5Var, ai2 ai2Var, Object obj) {
        while (ewe.c(ai2Var.e, false, new ny5(this, oy5Var, ai2Var, obj)) == vq7.a) {
            ai2Var = E(ai2Var);
            if (ai2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final zh2 attachChild(ci2 ci2Var) {
        vy5 vy5Var;
        br2 br2Var;
        br2 br2Var2;
        ai2 ai2Var = new ai2(ci2Var);
        ai2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof z34) {
                z34 z34Var = (z34) v;
                if (z34Var.a) {
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long j = b;
                        vy5Var = this;
                        if (unsafe.compareAndSwapObject(vy5Var, j, v, ai2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(vy5Var, j) == v) {
                            this = vy5Var;
                        }
                    }
                } else {
                    vy5Var = this;
                    vy5Var.I(z34Var);
                }
                this = vy5Var;
            } else {
                vy5Var = this;
                boolean z = v instanceof hs5;
                vq7 vq7Var = vq7.a;
                Throwable th = null;
                if (z) {
                    uq7 b2 = ((hs5) v).b();
                    if (b2 == null) {
                        vy5Var.J((ly5) v);
                        this = vy5Var;
                    } else if (!b2.c(ai2Var, 7)) {
                        boolean c2 = b2.c(ai2Var, 3);
                        Object v2 = vy5Var.v();
                        if (v2 instanceof oy5) {
                            th = ((oy5) v2).c();
                        } else {
                            if (v2 instanceof br2) {
                                br2Var2 = (br2) v2;
                            } else {
                                br2Var2 = null;
                            }
                            if (br2Var2 != null) {
                                th = br2Var2.a;
                            }
                        }
                        ai2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return vq7Var;
                    }
                } else {
                    Object v3 = vy5Var.v();
                    if (v3 instanceof br2) {
                        br2Var = (br2) v3;
                    } else {
                        br2Var = null;
                    }
                    if (br2Var != null) {
                        th = br2Var.a;
                    }
                    ai2Var.l(th);
                    return vq7Var;
                }
            }
        }
        return ai2Var;
    }

    public final Object await(dy2 dy2Var) {
        return h(dy2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new iy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, hu4 hu4Var) {
        return hu4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final oy2 get(py2 py2Var) {
        return kje.a(this, py2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof oy5) {
            Throwable c2 = ((oy5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new iy5(concat, c2, this);
                }
                return cancellationException;
            }
            b95.h(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof hs5)) {
            if (v instanceof br2) {
                return M(this, ((br2) v).a);
            }
            return new iy5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            b95.h(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final cda getChildren() {
        return new ida(new ry5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        br2 br2Var;
        Object v = v();
        if (!(v instanceof hs5)) {
            if (v instanceof br2) {
                br2Var = (br2) v;
            } else {
                br2Var = null;
            }
            if (br2Var == null) {
                return null;
            }
            return br2Var.a;
        }
        qmb.g("This job has not completed yet");
        return null;
    }

    @Override
    public final py2 getKey() {
        return qi5.c;
    }

    public final Object h(dy2 dy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof hs5)) {
                if (!(v instanceof br2)) {
                    return vkd.a(v);
                }
                throw ((br2) v).a;
            }
        } while (K(v) < 0);
        my5 my5Var = new my5(sve.a(dy2Var), this);
        my5Var.s();
        my5Var.v(new eb1(ewe.c(this, true, new ij9(my5Var)), (byte) 2));
        return my5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy5.i(java.lang.Object):boolean");
    }

    @Override
    public final lq3 invokeOnCompletion(boolean z, boolean z2, tt4 tt4Var) {
        ly5 qw5Var;
        if (z) {
            qw5Var = new pw5(tt4Var);
        } else {
            qw5Var = new qw5(tt4Var);
        }
        return z(z2, qw5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof hs5) && ((hs5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof br2)) {
            if (!(v instanceof oy5) || !((oy5) v).d()) {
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
    public final Object join(dy2 dy2Var) {
        Object v;
        jec jecVar;
        do {
            v = v();
            boolean z = v instanceof hs5;
            jecVar = jec.a;
            if (!z) {
                ewe.a(dy2Var.getContext());
                return jecVar;
            }
        } while (K(v) < 0);
        jb1 jb1Var = new jb1(1, sve.a(dy2Var));
        jb1Var.s();
        jb1Var.v(new eb1(ewe.c(this, true, new jj9(jb1Var)), (byte) 2));
        Object q = jb1Var.q();
        zy2 zy2Var = zy2.a;
        if (q != zy2Var) {
            q = jecVar;
        }
        if (q == zy2Var) {
            return q;
        }
        return jecVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            zh2 zh2Var = (zh2) dx.a.getObjectVolatile(this, a);
            if (zh2Var != null && zh2Var != vq7.a) {
                if (!zh2Var.a(th) && !z) {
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
    public final qy2 minusKey(py2 py2Var) {
        return kje.b(this, py2Var);
    }

    public final void n(hs5 hs5Var, Object obj) {
        br2 br2Var;
        Throwable th;
        Unsafe unsafe = dx.a;
        long j = a;
        zh2 zh2Var = (zh2) unsafe.getObjectVolatile((Object) this, j);
        if (zh2Var != null) {
            zh2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, vq7.a);
        }
        ?? r1 = 0;
        if (obj instanceof br2) {
            br2Var = (br2) obj;
        } else {
            br2Var = null;
        }
        if (br2Var != null) {
            th = br2Var.a;
        } else {
            th = null;
        }
        if (hs5Var instanceof ly5) {
            try {
                ((ly5) hs5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + hs5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        uq7 b2 = hs5Var.b();
        if (b2 != null) {
            b2.c(new ka6(1), 1);
            Object f = b2.f();
            f.getClass();
            ch6 ch6Var = (ch6) f;
            while (!ch6Var.equals(b2)) {
                if (ch6Var instanceof ly5) {
                    try {
                        ((ly5) ch6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            hqe.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + ch6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                ch6Var = ch6Var.g();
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
        vy5 vy5Var = (vy5) obj;
        Object v = vy5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof oy5) {
            th = ((oy5) v).c();
        } else if (v instanceof br2) {
            th = ((br2) v).a;
        } else if (!(v instanceof hs5)) {
            th = null;
        } else {
            b95.h(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new iy5("Parent job is ".concat(L(v)), th, vy5Var);
        }
        return cancellationException;
    }

    public final Object p(oy5 oy5Var, Object obj) {
        br2 br2Var;
        oy5 oy5Var2;
        Throwable th;
        Throwable r;
        is5 is5Var;
        vy5 vy5Var;
        oy5 oy5Var3;
        Throwable th2 = null;
        if (obj instanceof br2) {
            br2Var = (br2) obj;
        } else {
            br2Var = null;
        }
        if (br2Var != null) {
            th2 = br2Var.a;
        }
        synchronized (oy5Var) {
            try {
                oy5Var.d();
                ArrayList f = oy5Var.f(th2);
                r = r(oy5Var, f);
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
                                    hqe.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        oy5Var2 = oy5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                oy5Var2 = oy5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new br2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            dx.a.compareAndSwapInt((br2) obj, br2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof hs5) {
            is5Var = new is5((hs5) obj);
        } else {
            is5Var = obj;
        }
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            vy5Var = this;
            oy5Var3 = oy5Var;
            if (unsafe.compareAndSwapObject(vy5Var, j, oy5Var3, is5Var) || unsafe.getObjectVolatile(vy5Var, j) != oy5Var3) {
                break;
            }
            this = vy5Var;
            oy5Var = oy5Var3;
        }
        vy5Var.n(oy5Var3, obj);
        return obj;
    }

    @Override
    public final qy2 plus(qy2 qy2Var) {
        return kje.c(this, qy2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof hs5)) {
            if (!(v instanceof br2)) {
                return vkd.a(v);
            }
            throw ((br2) v).a;
        }
        qmb.g("This job has not completed yet");
        return null;
    }

    public final Throwable r(oy5 oy5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!oy5Var.d()) {
                return null;
            }
            return new iy5(l(), null, this);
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
        if (th2 instanceof pxb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof pxb)) {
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
        return this instanceof yq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ra3.a(this);
    }

    public final uq7 u(hs5 hs5Var) {
        uq7 b2 = hs5Var.b();
        if (b2 == null) {
            if (hs5Var instanceof z34) {
                return new ch6();
            }
            if (hs5Var instanceof ly5) {
                J((ly5) hs5Var);
                return null;
            }
            b95.h(hs5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return dx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(hy5 hy5Var) {
        long j = a;
        vq7 vq7Var = vq7.a;
        if (hy5Var == null) {
            dx.a.putObjectVolatile(this, j, vq7Var);
            return;
        }
        hy5Var.start();
        zh2 attachChild = hy5Var.attachChild(this);
        Unsafe unsafe = dx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof hs5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, vq7Var);
        }
    }

    public final defpackage.lq3 z(boolean r7, defpackage.ly5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy5.z(boolean, ly5):lq3");
    }

    @Override
    public final lq3 invokeOnCompletion(tt4 tt4Var) {
        return z(true, new qw5(tt4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(cr2 cr2Var) {
        throw cr2Var;
    }
}
