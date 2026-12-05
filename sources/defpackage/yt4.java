package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class yt4 {
    public final cq4 a;
    public final ofa b;
    public final is4 c;
    public boolean d = false;
    public int e = -1;

    public yt4(cq4 cq4Var, ofa ofaVar, ClassLoader classLoader, ft4 ft4Var, Bundle bundle) {
        this.a = cq4Var;
        this.b = ofaVar;
        xt4 xt4Var = (xt4) bundle.getParcelable("state");
        is4 a = ft4Var.a(xt4Var.a);
        a.e = xt4Var.b;
        a.E = xt4Var.c;
        a.G = xt4Var.d;
        a.H = true;
        a.O = xt4Var.e;
        a.P = xt4Var.f;
        a.Q = xt4Var.h;
        a.T = xt4Var.n;
        a.x = xt4Var.r;
        a.S = xt4Var.s;
        a.R = xt4Var.w;
        a.d0 = g76.values()[xt4Var.x];
        a.n = xt4Var.y;
        a.r = xt4Var.E;
        a.Y = xt4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (lt4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + is4Var);
        }
        Bundle bundle = is4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        is4Var.M.R();
        is4Var.a = 3;
        is4Var.V = false;
        is4Var.w();
        if (is4Var.V) {
            if (lt4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + is4Var);
            }
            is4Var.b = null;
            mt4 mt4Var = is4Var.M;
            mt4Var.H = false;
            mt4Var.I = false;
            mt4Var.O.g = false;
            mt4Var.u(4);
            this.a.b(is4Var, false);
            return;
        }
        ol4.f(is4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + is4Var);
        }
        is4 is4Var2 = is4Var.h;
        yt4 yt4Var = null;
        ofa ofaVar = this.b;
        if (is4Var2 != null) {
            yt4 yt4Var2 = (yt4) ((HashMap) ofaVar.b).get(is4Var2.e);
            if (yt4Var2 != null) {
                is4Var.n = is4Var.h.e;
                is4Var.h = null;
                yt4Var = yt4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(is4Var);
                is4 is4Var3 = is4Var.h;
                sb.append(" declared target fragment ");
                sb.append(is4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = is4Var.n;
            if (str != null && (yt4Var = (yt4) ((HashMap) ofaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(is4Var);
                sb2.append(" declared target fragment ");
                xob.c(a10.k(sb2, is4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (yt4Var != null) {
            yt4Var.j();
        }
        lt4 lt4Var = is4Var.K;
        is4Var.L = lt4Var.w;
        is4Var.N = lt4Var.y;
        cq4 cq4Var = this.a;
        cq4Var.I(is4Var, false);
        ArrayList arrayList = is4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fs4) obj).a();
        }
        arrayList.clear();
        is4Var.M.b(is4Var.L, is4Var.h(), is4Var);
        is4Var.a = 0;
        is4Var.V = false;
        is4Var.y(is4Var.L.b);
        if (is4Var.V) {
            Iterator it = is4Var.K.p.iterator();
            while (it.hasNext()) {
                ((pt4) it.next()).a();
            }
            mt4 mt4Var = is4Var.M;
            mt4Var.H = false;
            mt4Var.I = false;
            mt4Var.O.g = false;
            mt4Var.u(0);
            cq4Var.m(is4Var, false);
            return;
        }
        ol4.f(is4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        se3 se3Var;
        is4 is4Var = this.c;
        if (is4Var.K == null) {
            return is4Var.a;
        }
        int i = this.e;
        int ordinal = is4Var.d0.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        i = Math.min(i, -1);
                    }
                } else {
                    i = Math.min(i, 5);
                }
            } else {
                i = Math.min(i, 1);
            }
        } else {
            i = Math.min(i, 0);
        }
        if (is4Var.E) {
            boolean z = is4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, is4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (is4Var.G && is4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!is4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = is4Var.W;
        if (viewGroup != null) {
            is4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof se3) {
                se3Var = (se3) tag;
            } else {
                se3Var = new se3(viewGroup);
                viewGroup.setTag(2131296663, se3Var);
            }
            Iterator it = se3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = se3Var.c.iterator();
                if (it2.hasNext()) {
                    vva vvaVar = (vva) it2.next();
                    throw null;
                }
            } else {
                vva vvaVar2 = (vva) it.next();
                throw null;
            }
        }
        if (is4Var.x) {
            if (is4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (is4Var.X && is4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (is4Var.y) {
            i = Math.max(i, 3);
        }
        if (lt4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + is4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + is4Var);
        }
        Bundle bundle2 = is4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!is4Var.b0) {
            cq4 cq4Var = this.a;
            cq4Var.L(is4Var, false);
            is4Var.M.R();
            is4Var.a = 1;
            is4Var.V = false;
            is4Var.e0.a(new Object());
            is4Var.z(bundle);
            is4Var.b0 = true;
            if (is4Var.V) {
                is4Var.e0.e(f76.ON_CREATE);
                cq4Var.n(is4Var, false);
                return;
            }
            ol4.f(is4Var, " did not call through to super.onCreate()");
            return;
        }
        is4Var.a = 1;
        is4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        is4 is4Var = this.c;
        if (is4Var.E) {
            return;
        }
        if (lt4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + is4Var);
        }
        Bundle bundle2 = is4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = is4Var.D(bundle);
        ViewGroup viewGroup2 = is4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = is4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) is4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!is4Var.H && !is4Var.G) {
                            try {
                                str = is4Var.K().getResources().getResourceName(is4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(is4Var.P) + " (" + str + ") for fragment " + is4Var);
                        }
                    } else if (!(viewGroup instanceof ms4)) {
                        zt4 zt4Var = au4.a;
                        au4.b(new qt4(is4Var, "Attempting to add fragment " + is4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        au4.a(is4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + is4Var + " for a container view with no id");
                }
            }
        }
        is4Var.W = viewGroup;
        is4Var.J(D, viewGroup, bundle);
        is4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        is4 o;
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + is4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (is4Var.x && !is4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        ofa ofaVar = this.b;
        if (z) {
            ofaVar.I(is4Var.e, null);
        } else {
            ot4 ot4Var = (ot4) ofaVar.d;
            if (ot4Var.b.containsKey(is4Var.e) && ot4Var.e) {
                z2 = ot4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = is4Var.n;
                if (str != null && (o = ofaVar.o(str)) != null && o.T) {
                    is4Var.h = o;
                }
                is4Var.a = 0;
                return;
            }
        }
        ks4 ks4Var = is4Var.L;
        if (ks4Var != null) {
            z3 = ((ot4) ofaVar.d).f;
        } else {
            Context context = ks4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((ot4) ofaVar.d).c(is4Var, false);
        }
        is4Var.M.l();
        is4Var.e0.e(f76.ON_DESTROY);
        is4Var.a = 0;
        is4Var.V = false;
        is4Var.b0 = false;
        is4Var.A();
        if (is4Var.V) {
            this.a.o(is4Var, false);
            ArrayList s = ofaVar.s();
            int size = s.size();
            while (i < size) {
                Object obj = s.get(i);
                i++;
                yt4 yt4Var = (yt4) obj;
                if (yt4Var != null) {
                    is4 is4Var2 = yt4Var.c;
                    if (is4Var.e.equals(is4Var2.n)) {
                        is4Var2.h = is4Var;
                        is4Var2.n = null;
                    }
                }
            }
            String str2 = is4Var.n;
            if (str2 != null) {
                is4Var.h = ofaVar.o(str2);
            }
            ofaVar.z(this);
            return;
        }
        ol4.f(is4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + is4Var);
        }
        is4Var.M.u(1);
        is4Var.a = 1;
        is4Var.V = false;
        is4Var.B();
        if (is4Var.V) {
            qva qvaVar = ((ef6) new mc9(is4Var.f(), ef6.d).j(ef6.class)).b;
            int i = qvaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((df6) qvaVar.b[i2]).j();
            }
            is4Var.I = false;
            this.a.U(is4Var, false);
            is4Var.W = null;
            is4Var.f0.i(null);
            is4Var.F = false;
            return;
        }
        ol4.f(is4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + is4Var);
        }
        is4Var.a = -1;
        is4Var.V = false;
        is4Var.C();
        if (is4Var.V) {
            mt4 mt4Var = is4Var.M;
            if (!mt4Var.J) {
                mt4Var.l();
                is4Var.M = new lt4();
            }
            this.a.x(is4Var, false);
            is4Var.a = -1;
            is4Var.L = null;
            is4Var.N = null;
            is4Var.K = null;
            if (!is4Var.x || is4Var.v()) {
                ot4 ot4Var = (ot4) this.b.d;
                if (ot4Var.b.containsKey(is4Var.e) && ot4Var.e) {
                    z = ot4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (lt4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + is4Var);
            }
            is4Var.s();
            return;
        }
        ol4.f(is4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        is4 is4Var = this.c;
        if (is4Var.E && is4Var.F && !is4Var.I) {
            if (lt4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + is4Var);
            }
            Bundle bundle2 = is4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            is4Var.J(is4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        ofa ofaVar = this.b;
        boolean z = this.d;
        is4 is4Var = this.c;
        if (z) {
            if (lt4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + is4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = is4Var.a;
                if (c != i) {
                    if (c > i) {
                        switch (i + 1) {
                            case 0:
                                b();
                                continue;
                            case 1:
                                d();
                                continue;
                            case 2:
                                i();
                                e();
                                continue;
                            case 3:
                                a();
                                continue;
                            case 4:
                                is4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                is4Var.a = 6;
                                continue;
                            case 7:
                                m();
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        switch (i - 1) {
                            case -1:
                                h();
                                continue;
                            case 0:
                                f();
                                continue;
                            case 1:
                                g();
                                is4Var.a = 1;
                                continue;
                            case 2:
                                is4Var.F = false;
                                is4Var.a = 2;
                                continue;
                            case 3:
                                if (lt4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + is4Var);
                                }
                                is4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                is4Var.a = 5;
                                continue;
                            case 6:
                                k();
                                continue;
                            default:
                                continue;
                        }
                    }
                    z2 = true;
                } else {
                    if (!z2 && i == -1 && is4Var.x && !is4Var.v()) {
                        if (lt4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + is4Var);
                        }
                        ((ot4) ofaVar.d).c(is4Var, true);
                        ofaVar.z(this);
                        if (lt4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + is4Var);
                        }
                        is4Var.s();
                    }
                    if (is4Var.a0) {
                        lt4 lt4Var = is4Var.K;
                        if (lt4Var != null && is4Var.w && lt4.L(is4Var)) {
                            lt4Var.G = true;
                        }
                        is4Var.a0 = false;
                        is4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + is4Var);
        }
        is4Var.M.u(5);
        is4Var.e0.e(f76.ON_PAUSE);
        is4Var.a = 6;
        is4Var.V = false;
        is4Var.E();
        if (is4Var.V) {
            this.a.B(is4Var, false);
        } else {
            ol4.f(is4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        is4 is4Var = this.c;
        Bundle bundle = is4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (is4Var.b.getBundle("savedInstanceState") == null) {
                is4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                is4Var.c = is4Var.b.getSparseParcelableArray("viewState");
                is4Var.d = is4Var.b.getBundle("viewRegistryState");
                xt4 xt4Var = (xt4) is4Var.b.getParcelable("state");
                if (xt4Var != null) {
                    is4Var.n = xt4Var.y;
                    is4Var.r = xt4Var.E;
                    is4Var.Y = xt4Var.F;
                }
                if (!is4Var.Y) {
                    is4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + is4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + is4Var);
        }
        hs4 hs4Var = is4Var.Z;
        if (hs4Var == null) {
            view = null;
        } else {
            view = hs4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        is4Var.j().i = null;
        is4Var.M.R();
        is4Var.M.A(true);
        is4Var.a = 7;
        is4Var.V = false;
        is4Var.F();
        if (is4Var.V) {
            is4Var.e0.e(f76.ON_RESUME);
            mt4 mt4Var = is4Var.M;
            mt4Var.H = false;
            mt4Var.I = false;
            mt4Var.O.g = false;
            mt4Var.u(7);
            this.a.N(is4Var, false);
            this.b.I(is4Var.e, null);
            is4Var.b = null;
            is4Var.c = null;
            is4Var.d = null;
            return;
        }
        ol4.f(is4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + is4Var);
        }
        is4Var.M.R();
        is4Var.M.A(true);
        is4Var.a = 5;
        is4Var.V = false;
        is4Var.H();
        if (is4Var.V) {
            is4Var.e0.e(f76.ON_START);
            mt4 mt4Var = is4Var.M;
            mt4Var.H = false;
            mt4Var.I = false;
            mt4Var.O.g = false;
            mt4Var.u(5);
            this.a.S(is4Var, false);
            return;
        }
        ol4.f(is4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = lt4.K(3);
        is4 is4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + is4Var);
        }
        mt4 mt4Var = is4Var.M;
        mt4Var.I = true;
        mt4Var.O.g = true;
        mt4Var.u(4);
        is4Var.e0.e(f76.ON_STOP);
        is4Var.a = 4;
        is4Var.V = false;
        is4Var.I();
        if (is4Var.V) {
            this.a.T(is4Var, false);
        } else {
            ol4.f(is4Var, " did not call through to super.onStop()");
        }
    }

    public yt4(cq4 cq4Var, ofa ofaVar, is4 is4Var) {
        this.a = cq4Var;
        this.b = ofaVar;
        this.c = is4Var;
    }

    public yt4(cq4 cq4Var, ofa ofaVar, is4 is4Var, Bundle bundle) {
        this.a = cq4Var;
        this.b = ofaVar;
        this.c = is4Var;
        is4Var.c = null;
        is4Var.d = null;
        is4Var.J = 0;
        is4Var.F = false;
        is4Var.w = false;
        is4 is4Var2 = is4Var.h;
        is4Var.n = is4Var2 != null ? is4Var2.e : null;
        is4Var.h = null;
        is4Var.b = bundle;
        is4Var.f = bundle.getBundle("arguments");
    }
}
