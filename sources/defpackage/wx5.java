package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class wx5 implements ix5, jh2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = ex.a;
        b = unsafe.objectFieldOffset(wx5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(wx5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public wx5(boolean z) {
        c34 c34Var;
        if (z) {
            c34Var = sjd.g;
        } else {
            c34Var = sjd.f;
        }
        this._state$volatile = c34Var;
    }

    public static hh2 E(eg6 eg6Var) {
        while (eg6Var.i()) {
            eg6Var = eg6Var.h();
        }
        while (true) {
            eg6Var = eg6Var.g();
            if (!eg6Var.i()) {
                if (eg6Var instanceof hh2) {
                    return (hh2) eg6Var;
                }
                if (eg6Var instanceof sp7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof px5) {
            px5 px5Var = (px5) obj;
            if (px5Var.d()) {
                return "Cancelling";
            }
            if (px5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof kr5) {
            if (((kr5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof iq2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(wx5 wx5Var, Throwable th) {
        CancellationException cancellationException;
        wx5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new jx5(wx5Var.l(), th, wx5Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof pk0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == sjd.a) {
                return false;
            }
            if (N == sjd.b) {
                return true;
            }
        } while (N == sjd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        iq2 iq2Var;
        do {
            N = N(v(), obj);
            if (N == sjd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof iq2) {
                    iq2Var = (iq2) obj;
                } else {
                    iq2Var = null;
                }
                if (iq2Var != null) {
                    th = iq2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == sjd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(sp7 sp7Var, Throwable th) {
        sp7Var.c(new m96(4), 4);
        Object f = sp7Var.f();
        f.getClass();
        eg6 eg6Var = (eg6) f;
        ?? r1 = 0;
        while (!eg6Var.equals(sp7Var)) {
            if ((eg6Var instanceof mx5) && ((mx5) eg6Var).k()) {
                try {
                    ((mx5) eg6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        epe.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + eg6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            eg6Var = eg6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(c34 c34Var) {
        jr5 jr5Var;
        ?? eg6Var = new eg6();
        if (c34Var.a) {
            jr5Var = eg6Var;
        } else {
            jr5Var = new jr5(eg6Var);
        }
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            wx5 wx5Var = this;
            c34 c34Var2 = c34Var;
            if (unsafe.compareAndSwapObject(wx5Var, j, c34Var2, jr5Var) || unsafe.getObjectVolatile(wx5Var, j) != c34Var2) {
                return;
            }
            this = wx5Var;
            c34Var = c34Var2;
        }
    }

    public final void J(mx5 mx5Var) {
        mx5 mx5Var2;
        wx5 wx5Var;
        eg6 eg6Var = new eg6();
        Unsafe unsafe = ex.a;
        unsafe.putObjectVolatile(eg6Var, eg6.b, mx5Var);
        long j = eg6.a;
        unsafe.putObjectVolatile(eg6Var, j, mx5Var);
        loop0: while (true) {
            if (mx5Var.f() != mx5Var) {
                mx5Var2 = mx5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                mx5Var2 = mx5Var;
                if (unsafe2.compareAndSwapObject(mx5Var2, eg6.a, mx5Var, eg6Var)) {
                    eg6Var.e(mx5Var2);
                    break loop0;
                }
                wx5Var = this;
                mx5Var = mx5Var2;
                if (unsafe2.getObjectVolatile(mx5Var2, j) != mx5Var2) {
                    break;
                }
                this = wx5Var;
            }
            this = wx5Var;
        }
        eg6 g = mx5Var2.g();
        while (true) {
            Unsafe unsafe3 = ex.a;
            long j2 = b;
            wx5 wx5Var2 = this;
            if (unsafe3.compareAndSwapObject(wx5Var2, j2, mx5Var2, g) || unsafe3.getObjectVolatile(wx5Var2, j2) != mx5Var2) {
                return;
            }
            this = wx5Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof c34;
        long j = b;
        if (z) {
            if (((c34) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                wx5 wx5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(wx5Var, b, obj2, sjd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(wx5Var, j) == obj2) {
                    this = wx5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            wx5 wx5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof jr5) {
                sp7 sp7Var = ((jr5) obj3).a;
                do {
                    wx5 wx5Var3 = wx5Var2;
                    unsafe = ex.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(wx5Var3, b, obj4, sp7Var);
                    wx5Var2 = wx5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(wx5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        lr5 lr5Var;
        px5 px5Var;
        iq2 iq2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof kr5)) {
            return sjd.a;
        }
        if (((obj instanceof c34) || (obj instanceof mx5)) && !(obj instanceof hh2) && !(obj2 instanceof iq2)) {
            kr5 kr5Var = (kr5) obj;
            if (obj2 instanceof kr5) {
                lr5Var = new lr5((kr5) obj2);
            } else {
                lr5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                long j2 = b;
                wx5 wx5Var = this;
                if (unsafe2.compareAndSwapObject(wx5Var, j2, kr5Var, lr5Var)) {
                    wx5Var.G(obj2);
                    wx5Var.n(kr5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(wx5Var, j2) != kr5Var) {
                    return sjd.c;
                } else {
                    this = wx5Var;
                }
            }
        } else {
            wx5 wx5Var2 = this;
            kr5 kr5Var2 = (kr5) obj;
            sp7 u = wx5Var2.u(kr5Var2);
            if (u == null) {
                return sjd.c;
            }
            Throwable th = null;
            if (kr5Var2 instanceof px5) {
                px5Var = (px5) kr5Var2;
            } else {
                px5Var = null;
            }
            if (px5Var == null) {
                px5Var = new px5(u, null);
            }
            px5 px5Var2 = px5Var;
            synchronized (px5Var2) {
                if (px5Var2.e()) {
                    return sjd.a;
                }
                ex.a.putIntVolatile(px5Var2, px5.c, 1);
                if (px5Var2 != kr5Var2) {
                    do {
                        unsafe = ex.a;
                        j = b;
                        wx5 wx5Var3 = wx5Var2;
                        wx5Var2 = wx5Var3;
                        if (!unsafe.compareAndSwapObject(wx5Var3, j, kr5Var2, px5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(wx5Var2, j) == kr5Var2);
                    return sjd.c;
                }
                boolean d = px5Var2.d();
                if (obj2 instanceof iq2) {
                    iq2Var = (iq2) obj2;
                } else {
                    iq2Var = null;
                }
                if (iq2Var != null) {
                    px5Var2.a(iq2Var.a);
                }
                Throwable c2 = px5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    wx5Var2.F(u, th);
                }
                hh2 E = E(u);
                if (E != null && wx5Var2.O(px5Var2, E, obj2)) {
                    return sjd.b;
                }
                u.c(new m96(2), 2);
                hh2 E2 = E(u);
                if (E2 != null && wx5Var2.O(px5Var2, E2, obj2)) {
                    return sjd.b;
                }
                return wx5Var2.p(px5Var2, obj2);
            }
        }
    }

    public final boolean O(px5 px5Var, hh2 hh2Var, Object obj) {
        while (yue.c(hh2Var.e, false, new ox5(this, px5Var, hh2Var, obj)) == tp7.a) {
            hh2Var = E(hh2Var);
            if (hh2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final gh2 attachChild(jh2 jh2Var) {
        wx5 wx5Var;
        iq2 iq2Var;
        iq2 iq2Var2;
        hh2 hh2Var = new hh2(jh2Var);
        hh2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof c34) {
                c34 c34Var = (c34) v;
                if (c34Var.a) {
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j = b;
                        wx5Var = this;
                        if (unsafe.compareAndSwapObject(wx5Var, j, v, hh2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(wx5Var, j) == v) {
                            this = wx5Var;
                        }
                    }
                } else {
                    wx5Var = this;
                    wx5Var.I(c34Var);
                }
                this = wx5Var;
            } else {
                wx5Var = this;
                boolean z = v instanceof kr5;
                tp7 tp7Var = tp7.a;
                Throwable th = null;
                if (z) {
                    sp7 b2 = ((kr5) v).b();
                    if (b2 == null) {
                        wx5Var.J((mx5) v);
                        this = wx5Var;
                    } else if (!b2.c(hh2Var, 7)) {
                        boolean c2 = b2.c(hh2Var, 3);
                        Object v2 = wx5Var.v();
                        if (v2 instanceof px5) {
                            th = ((px5) v2).c();
                        } else {
                            if (v2 instanceof iq2) {
                                iq2Var2 = (iq2) v2;
                            } else {
                                iq2Var2 = null;
                            }
                            if (iq2Var2 != null) {
                                th = iq2Var2.a;
                            }
                        }
                        hh2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return tp7Var;
                    }
                } else {
                    Object v3 = wx5Var.v();
                    if (v3 instanceof iq2) {
                        iq2Var = (iq2) v3;
                    } else {
                        iq2Var = null;
                    }
                    if (iq2Var != null) {
                        th = iq2Var.a;
                    }
                    hh2Var.l(th);
                    return tp7Var;
                }
            }
        }
        return hh2Var;
    }

    public final Object await(kx2 kx2Var) {
        return h(kx2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new jx5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final vx2 get(wx2 wx2Var) {
        return cie.a(this, wx2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof px5) {
            Throwable c2 = ((px5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new jx5(concat, c2, this);
                }
                return cancellationException;
            }
            d85.h(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof kr5)) {
            if (v instanceof iq2) {
                return M(this, ((iq2) v).a);
            }
            return new jx5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            d85.h(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final yba getChildren() {
        return new eca(new sx5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        iq2 iq2Var;
        Object v = v();
        if (!(v instanceof kr5)) {
            if (v instanceof iq2) {
                iq2Var = (iq2) v;
            } else {
                iq2Var = null;
            }
            if (iq2Var == null) {
                return null;
            }
            return iq2Var.a;
        }
        llb.g("This job has not completed yet");
        return null;
    }

    @Override
    public final wx2 getKey() {
        return sh5.c;
    }

    public final Object h(kx2 kx2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof kr5)) {
                if (!(v instanceof iq2)) {
                    return sjd.a(v);
                }
                throw ((iq2) v).a;
            }
        } while (K(v) < 0);
        nx5 nx5Var = new nx5(pue.a(kx2Var), this);
        nx5Var.s();
        nx5Var.v(new sa1(yue.c(this, true, new ei9(nx5Var)), (byte) 2));
        return nx5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx5.i(java.lang.Object):boolean");
    }

    @Override
    public final rp3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var) {
        mx5 rv5Var;
        if (z) {
            rv5Var = new qv5(ws4Var);
        } else {
            rv5Var = new rv5(ws4Var);
        }
        return z(z2, rv5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof kr5) && ((kr5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof iq2)) {
            if (!(v instanceof px5) || !((px5) v).d()) {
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
    public final Object join(kx2 kx2Var) {
        Object v;
        edc edcVar;
        do {
            v = v();
            boolean z = v instanceof kr5;
            edcVar = edc.a;
            if (!z) {
                yue.a(kx2Var.getContext());
                return edcVar;
            }
        } while (K(v) < 0);
        xa1 xa1Var = new xa1(1, pue.a(kx2Var));
        xa1Var.s();
        xa1Var.v(new sa1(yue.c(this, true, new fi9(xa1Var)), (byte) 2));
        Object q = xa1Var.q();
        gy2 gy2Var = gy2.a;
        if (q != gy2Var) {
            q = edcVar;
        }
        if (q == gy2Var) {
            return q;
        }
        return edcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            gh2 gh2Var = (gh2) ex.a.getObjectVolatile(this, a);
            if (gh2Var != null && gh2Var != tp7.a) {
                if (!gh2Var.a(th) && !z) {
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
    public final xx2 minusKey(wx2 wx2Var) {
        return cie.b(this, wx2Var);
    }

    public final void n(kr5 kr5Var, Object obj) {
        iq2 iq2Var;
        Throwable th;
        Unsafe unsafe = ex.a;
        long j = a;
        gh2 gh2Var = (gh2) unsafe.getObjectVolatile((Object) this, j);
        if (gh2Var != null) {
            gh2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, tp7.a);
        }
        ?? r1 = 0;
        if (obj instanceof iq2) {
            iq2Var = (iq2) obj;
        } else {
            iq2Var = null;
        }
        if (iq2Var != null) {
            th = iq2Var.a;
        } else {
            th = null;
        }
        if (kr5Var instanceof mx5) {
            try {
                ((mx5) kr5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + kr5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        sp7 b2 = kr5Var.b();
        if (b2 != null) {
            b2.c(new m96(1), 1);
            Object f = b2.f();
            f.getClass();
            eg6 eg6Var = (eg6) f;
            while (!eg6Var.equals(b2)) {
                if (eg6Var instanceof mx5) {
                    try {
                        ((mx5) eg6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            epe.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + eg6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                eg6Var = eg6Var.g();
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
        wx5 wx5Var = (wx5) obj;
        Object v = wx5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof px5) {
            th = ((px5) v).c();
        } else if (v instanceof iq2) {
            th = ((iq2) v).a;
        } else if (!(v instanceof kr5)) {
            th = null;
        } else {
            d85.h(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new jx5("Parent job is ".concat(L(v)), th, wx5Var);
        }
        return cancellationException;
    }

    public final Object p(px5 px5Var, Object obj) {
        iq2 iq2Var;
        px5 px5Var2;
        Throwable th;
        Throwable r;
        lr5 lr5Var;
        wx5 wx5Var;
        px5 px5Var3;
        Throwable th2 = null;
        if (obj instanceof iq2) {
            iq2Var = (iq2) obj;
        } else {
            iq2Var = null;
        }
        if (iq2Var != null) {
            th2 = iq2Var.a;
        }
        synchronized (px5Var) {
            try {
                px5Var.d();
                ArrayList f = px5Var.f(th2);
                r = r(px5Var, f);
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
                                    epe.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        px5Var2 = px5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                px5Var2 = px5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new iq2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ex.a.compareAndSwapInt((iq2) obj, iq2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof kr5) {
            lr5Var = new lr5((kr5) obj);
        } else {
            lr5Var = obj;
        }
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            wx5Var = this;
            px5Var3 = px5Var;
            if (unsafe.compareAndSwapObject(wx5Var, j, px5Var3, lr5Var) || unsafe.getObjectVolatile(wx5Var, j) != px5Var3) {
                break;
            }
            this = wx5Var;
            px5Var = px5Var3;
        }
        wx5Var.n(px5Var3, obj);
        return obj;
    }

    @Override
    public final xx2 plus(xx2 xx2Var) {
        return cie.c(this, xx2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof kr5)) {
            if (!(v instanceof iq2)) {
                return sjd.a(v);
            }
            throw ((iq2) v).a;
        }
        llb.g("This job has not completed yet");
        return null;
    }

    public final Throwable r(px5 px5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!px5Var.d()) {
                return null;
            }
            return new jx5(l(), null, this);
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
        if (th2 instanceof jwb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof jwb)) {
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
        return this instanceof fq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + x93.a(this);
    }

    public final sp7 u(kr5 kr5Var) {
        sp7 b2 = kr5Var.b();
        if (b2 == null) {
            if (kr5Var instanceof c34) {
                return new eg6();
            }
            if (kr5Var instanceof mx5) {
                J((mx5) kr5Var);
                return null;
            }
            d85.h(kr5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return ex.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(ix5 ix5Var) {
        long j = a;
        tp7 tp7Var = tp7.a;
        if (ix5Var == null) {
            ex.a.putObjectVolatile(this, j, tp7Var);
            return;
        }
        ix5Var.start();
        gh2 attachChild = ix5Var.attachChild(this);
        Unsafe unsafe = ex.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof kr5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, tp7Var);
        }
    }

    public final defpackage.rp3 z(boolean r7, defpackage.mx5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx5.z(boolean, mx5):rp3");
    }

    @Override
    public final rp3 invokeOnCompletion(ws4 ws4Var) {
        return z(true, new rv5(ws4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(jq2 jq2Var) {
        throw jq2Var;
    }
}
