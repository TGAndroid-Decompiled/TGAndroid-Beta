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
public final class ws4 {
    public final ap4 a;
    public final rda b;
    public final gr4 c;
    public boolean d = false;
    public int e = -1;

    public ws4(ap4 ap4Var, rda rdaVar, ClassLoader classLoader, ds4 ds4Var, Bundle bundle) {
        this.a = ap4Var;
        this.b = rdaVar;
        vs4 vs4Var = (vs4) bundle.getParcelable("state");
        gr4 a = ds4Var.a(vs4Var.a);
        a.e = vs4Var.b;
        a.E = vs4Var.c;
        a.G = vs4Var.d;
        a.H = true;
        a.O = vs4Var.e;
        a.P = vs4Var.f;
        a.Q = vs4Var.h;
        a.T = vs4Var.n;
        a.x = vs4Var.r;
        a.S = vs4Var.s;
        a.R = vs4Var.w;
        a.d0 = c66.values()[vs4Var.x];
        a.n = vs4Var.y;
        a.r = vs4Var.E;
        a.Y = vs4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (js4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + gr4Var);
        }
        Bundle bundle = gr4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        gr4Var.M.R();
        gr4Var.a = 3;
        gr4Var.V = false;
        gr4Var.w();
        if (gr4Var.V) {
            if (js4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + gr4Var);
            }
            gr4Var.b = null;
            ks4 ks4Var = gr4Var.M;
            ks4Var.H = false;
            ks4Var.I = false;
            ks4Var.O.g = false;
            ks4Var.u(4);
            this.a.b(gr4Var, false);
            return;
        }
        kk4.f(gr4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + gr4Var);
        }
        gr4 gr4Var2 = gr4Var.h;
        ws4 ws4Var = null;
        rda rdaVar = this.b;
        if (gr4Var2 != null) {
            ws4 ws4Var2 = (ws4) ((HashMap) rdaVar.b).get(gr4Var2.e);
            if (ws4Var2 != null) {
                gr4Var.n = gr4Var.h.e;
                gr4Var.h = null;
                ws4Var = ws4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(gr4Var);
                gr4 gr4Var3 = gr4Var.h;
                sb.append(" declared target fragment ");
                sb.append(gr4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = gr4Var.n;
            if (str != null && (ws4Var = (ws4) ((HashMap) rdaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(gr4Var);
                sb2.append(" declared target fragment ");
                qmb.g(m00.k(sb2, gr4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (ws4Var != null) {
            ws4Var.j();
        }
        js4 js4Var = gr4Var.K;
        gr4Var.L = js4Var.w;
        gr4Var.N = js4Var.y;
        ap4 ap4Var = this.a;
        ap4Var.K(gr4Var, false);
        ArrayList arrayList = gr4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dr4) obj).a();
        }
        arrayList.clear();
        gr4Var.M.b(gr4Var.L, gr4Var.h(), gr4Var);
        gr4Var.a = 0;
        gr4Var.V = false;
        gr4Var.y(gr4Var.L.b);
        if (gr4Var.V) {
            Iterator it = gr4Var.K.p.iterator();
            while (it.hasNext()) {
                ((ns4) it.next()).a();
            }
            ks4 ks4Var = gr4Var.M;
            ks4Var.H = false;
            ks4Var.I = false;
            ks4Var.O.g = false;
            ks4Var.u(0);
            ap4Var.x(gr4Var, false);
            return;
        }
        kk4.f(gr4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        zd3 zd3Var;
        gr4 gr4Var = this.c;
        if (gr4Var.K == null) {
            return gr4Var.a;
        }
        int i = this.e;
        int ordinal = gr4Var.d0.ordinal();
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
        if (gr4Var.E) {
            boolean z = gr4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, gr4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (gr4Var.G && gr4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!gr4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = gr4Var.W;
        if (viewGroup != null) {
            gr4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof zd3) {
                zd3Var = (zd3) tag;
            } else {
                zd3Var = new zd3(viewGroup);
                viewGroup.setTag(2131296663, zd3Var);
            }
            Iterator it = zd3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = zd3Var.c.iterator();
                if (it2.hasNext()) {
                    ota otaVar = (ota) it2.next();
                    throw null;
                }
            } else {
                ota otaVar2 = (ota) it.next();
                throw null;
            }
        }
        if (gr4Var.x) {
            if (gr4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (gr4Var.X && gr4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (gr4Var.y) {
            i = Math.max(i, 3);
        }
        if (js4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + gr4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + gr4Var);
        }
        Bundle bundle2 = gr4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!gr4Var.b0) {
            ap4 ap4Var = this.a;
            ap4Var.L(gr4Var, false);
            gr4Var.M.R();
            gr4Var.a = 1;
            gr4Var.V = false;
            gr4Var.e0.a(new Object());
            gr4Var.z(bundle);
            gr4Var.b0 = true;
            if (gr4Var.V) {
                gr4Var.e0.e(b66.ON_CREATE);
                ap4Var.B(gr4Var, false);
                return;
            }
            kk4.f(gr4Var, " did not call through to super.onCreate()");
            return;
        }
        gr4Var.a = 1;
        gr4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        gr4 gr4Var = this.c;
        if (gr4Var.E) {
            return;
        }
        if (js4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + gr4Var);
        }
        Bundle bundle2 = gr4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = gr4Var.D(bundle);
        ViewGroup viewGroup2 = gr4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = gr4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) gr4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!gr4Var.H && !gr4Var.G) {
                            try {
                                str = gr4Var.K().getResources().getResourceName(gr4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(gr4Var.P) + " (" + str + ") for fragment " + gr4Var);
                        }
                    } else if (!(viewGroup instanceof kr4)) {
                        xs4 xs4Var = ys4.a;
                        ys4.b(new os4(gr4Var, "Attempting to add fragment " + gr4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        ys4.a(gr4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + gr4Var + " for a container view with no id");
                }
            }
        }
        gr4Var.W = viewGroup;
        gr4Var.J(D, viewGroup, bundle);
        gr4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        gr4 l;
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + gr4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (gr4Var.x && !gr4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        rda rdaVar = this.b;
        if (z) {
            rdaVar.H(gr4Var.e, null);
        } else {
            ms4 ms4Var = (ms4) rdaVar.d;
            if (ms4Var.b.containsKey(gr4Var.e) && ms4Var.e) {
                z2 = ms4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = gr4Var.n;
                if (str != null && (l = rdaVar.l(str)) != null && l.T) {
                    gr4Var.h = l;
                }
                gr4Var.a = 0;
                return;
            }
        }
        ir4 ir4Var = gr4Var.L;
        if (ir4Var != null) {
            z3 = ((ms4) rdaVar.d).f;
        } else {
            Context context = ir4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((ms4) rdaVar.d).c(gr4Var, false);
        }
        gr4Var.M.l();
        gr4Var.e0.e(b66.ON_DESTROY);
        gr4Var.a = 0;
        gr4Var.V = false;
        gr4Var.b0 = false;
        gr4Var.A();
        if (gr4Var.V) {
            this.a.E(gr4Var, false);
            ArrayList p = rdaVar.p();
            int size = p.size();
            while (i < size) {
                Object obj = p.get(i);
                i++;
                ws4 ws4Var = (ws4) obj;
                if (ws4Var != null) {
                    gr4 gr4Var2 = ws4Var.c;
                    if (gr4Var.e.equals(gr4Var2.n)) {
                        gr4Var2.h = gr4Var;
                        gr4Var2.n = null;
                    }
                }
            }
            String str2 = gr4Var.n;
            if (str2 != null) {
                gr4Var.h = rdaVar.l(str2);
            }
            rdaVar.x(this);
            return;
        }
        kk4.f(gr4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + gr4Var);
        }
        gr4Var.M.u(1);
        gr4Var.a = 1;
        gr4Var.V = false;
        gr4Var.B();
        if (gr4Var.V) {
            jta jtaVar = ((zd6) new wm8(gr4Var.f(), zd6.d).r(zd6.class)).b;
            int i = jtaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((yd6) jtaVar.b[i2]).j();
            }
            gr4Var.I = false;
            this.a.R(gr4Var, false);
            gr4Var.W = null;
            gr4Var.f0.i(null);
            gr4Var.F = false;
            return;
        }
        kk4.f(gr4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + gr4Var);
        }
        gr4Var.a = -1;
        gr4Var.V = false;
        gr4Var.C();
        if (gr4Var.V) {
            ks4 ks4Var = gr4Var.M;
            if (!ks4Var.J) {
                ks4Var.l();
                gr4Var.M = new js4();
            }
            this.a.G(gr4Var, false);
            gr4Var.a = -1;
            gr4Var.L = null;
            gr4Var.N = null;
            gr4Var.K = null;
            if (!gr4Var.x || gr4Var.v()) {
                ms4 ms4Var = (ms4) this.b.d;
                if (ms4Var.b.containsKey(gr4Var.e) && ms4Var.e) {
                    z = ms4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (js4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + gr4Var);
            }
            gr4Var.s();
            return;
        }
        kk4.f(gr4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        gr4 gr4Var = this.c;
        if (gr4Var.E && gr4Var.F && !gr4Var.I) {
            if (js4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + gr4Var);
            }
            Bundle bundle2 = gr4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            gr4Var.J(gr4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        rda rdaVar = this.b;
        boolean z = this.d;
        gr4 gr4Var = this.c;
        if (z) {
            if (js4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + gr4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = gr4Var.a;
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
                                gr4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                gr4Var.a = 6;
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
                                gr4Var.a = 1;
                                continue;
                            case 2:
                                gr4Var.F = false;
                                gr4Var.a = 2;
                                continue;
                            case 3:
                                if (js4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + gr4Var);
                                }
                                gr4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                gr4Var.a = 5;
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
                    if (!z2 && i == -1 && gr4Var.x && !gr4Var.v()) {
                        if (js4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + gr4Var);
                        }
                        ((ms4) rdaVar.d).c(gr4Var, true);
                        rdaVar.x(this);
                        if (js4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + gr4Var);
                        }
                        gr4Var.s();
                    }
                    if (gr4Var.a0) {
                        js4 js4Var = gr4Var.K;
                        if (js4Var != null && gr4Var.w && js4.L(gr4Var)) {
                            js4Var.G = true;
                        }
                        gr4Var.a0 = false;
                        gr4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + gr4Var);
        }
        gr4Var.M.u(5);
        gr4Var.e0.e(b66.ON_PAUSE);
        gr4Var.a = 6;
        gr4Var.V = false;
        gr4Var.E();
        if (gr4Var.V) {
            this.a.J(gr4Var, false);
        } else {
            kk4.f(gr4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        gr4 gr4Var = this.c;
        Bundle bundle = gr4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (gr4Var.b.getBundle("savedInstanceState") == null) {
                gr4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                gr4Var.c = gr4Var.b.getSparseParcelableArray("viewState");
                gr4Var.d = gr4Var.b.getBundle("viewRegistryState");
                vs4 vs4Var = (vs4) gr4Var.b.getParcelable("state");
                if (vs4Var != null) {
                    gr4Var.n = vs4Var.y;
                    gr4Var.r = vs4Var.E;
                    gr4Var.Y = vs4Var.F;
                }
                if (!gr4Var.Y) {
                    gr4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + gr4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + gr4Var);
        }
        fr4 fr4Var = gr4Var.Z;
        if (fr4Var == null) {
            view = null;
        } else {
            view = fr4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        gr4Var.j().i = null;
        gr4Var.M.R();
        gr4Var.M.A(true);
        gr4Var.a = 7;
        gr4Var.V = false;
        gr4Var.F();
        if (gr4Var.V) {
            gr4Var.e0.e(b66.ON_RESUME);
            ks4 ks4Var = gr4Var.M;
            ks4Var.H = false;
            ks4Var.I = false;
            ks4Var.O.g = false;
            ks4Var.u(7);
            this.a.M(gr4Var, false);
            this.b.H(gr4Var.e, null);
            gr4Var.b = null;
            gr4Var.c = null;
            gr4Var.d = null;
            return;
        }
        kk4.f(gr4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + gr4Var);
        }
        gr4Var.M.R();
        gr4Var.M.A(true);
        gr4Var.a = 5;
        gr4Var.V = false;
        gr4Var.H();
        if (gr4Var.V) {
            gr4Var.e0.e(b66.ON_START);
            ks4 ks4Var = gr4Var.M;
            ks4Var.H = false;
            ks4Var.I = false;
            ks4Var.O.g = false;
            ks4Var.u(5);
            this.a.O(gr4Var, false);
            return;
        }
        kk4.f(gr4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + gr4Var);
        }
        ks4 ks4Var = gr4Var.M;
        ks4Var.I = true;
        ks4Var.O.g = true;
        ks4Var.u(4);
        gr4Var.e0.e(b66.ON_STOP);
        gr4Var.a = 4;
        gr4Var.V = false;
        gr4Var.I();
        if (gr4Var.V) {
            this.a.Q(gr4Var, false);
        } else {
            kk4.f(gr4Var, " did not call through to super.onStop()");
        }
    }

    public ws4(ap4 ap4Var, rda rdaVar, gr4 gr4Var) {
        this.a = ap4Var;
        this.b = rdaVar;
        this.c = gr4Var;
    }

    public ws4(ap4 ap4Var, rda rdaVar, gr4 gr4Var, Bundle bundle) {
        this.a = ap4Var;
        this.b = rdaVar;
        this.c = gr4Var;
        gr4Var.c = null;
        gr4Var.d = null;
        gr4Var.J = 0;
        gr4Var.F = false;
        gr4Var.w = false;
        gr4 gr4Var2 = gr4Var.h;
        gr4Var.n = gr4Var2 != null ? gr4Var2.e : null;
        gr4Var.h = null;
        gr4Var.b = bundle;
        gr4Var.f = bundle.getBundle("arguments");
    }
}
