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
public final class zr4 {
    public final wn4 a;
    public final nca b;
    public final jq4 c;
    public boolean d = false;
    public int e = -1;

    public zr4(wn4 wn4Var, nca ncaVar, ClassLoader classLoader, gr4 gr4Var, Bundle bundle) {
        this.a = wn4Var;
        this.b = ncaVar;
        yr4 yr4Var = (yr4) bundle.getParcelable("state");
        jq4 a = gr4Var.a(yr4Var.a);
        a.e = yr4Var.b;
        a.E = yr4Var.c;
        a.G = yr4Var.d;
        a.H = true;
        a.O = yr4Var.e;
        a.P = yr4Var.f;
        a.Q = yr4Var.h;
        a.T = yr4Var.n;
        a.x = yr4Var.r;
        a.S = yr4Var.s;
        a.R = yr4Var.w;
        a.d0 = e56.values()[yr4Var.x];
        a.n = yr4Var.y;
        a.r = yr4Var.E;
        a.Y = yr4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (mr4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + jq4Var);
        }
        Bundle bundle = jq4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        jq4Var.M.R();
        jq4Var.a = 3;
        jq4Var.V = false;
        jq4Var.w();
        if (jq4Var.V) {
            if (mr4.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + jq4Var);
            }
            jq4Var.b = null;
            nr4 nr4Var = jq4Var.M;
            nr4Var.H = false;
            nr4Var.I = false;
            nr4Var.O.g = false;
            nr4Var.u(4);
            this.a.b(jq4Var, false);
            return;
        }
        oj4.f(jq4Var, " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + jq4Var);
        }
        jq4 jq4Var2 = jq4Var.h;
        zr4 zr4Var = null;
        nca ncaVar = this.b;
        if (jq4Var2 != null) {
            zr4 zr4Var2 = (zr4) ((HashMap) ncaVar.b).get(jq4Var2.e);
            if (zr4Var2 != null) {
                jq4Var.n = jq4Var.h.e;
                jq4Var.h = null;
                zr4Var = zr4Var2;
            } else {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(jq4Var);
                jq4 jq4Var3 = jq4Var.h;
                sb.append(" declared target fragment ");
                sb.append(jq4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
        } else {
            String str = jq4Var.n;
            if (str != null && (zr4Var = (zr4) ((HashMap) ncaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(jq4Var);
                sb2.append(" declared target fragment ");
                llb.g(b00.k(sb2, jq4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (zr4Var != null) {
            zr4Var.j();
        }
        mr4 mr4Var = jq4Var.K;
        jq4Var.L = mr4Var.w;
        jq4Var.N = mr4Var.y;
        wn4 wn4Var = this.a;
        wn4Var.I(jq4Var, false);
        ArrayList arrayList = jq4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gq4) obj).a();
        }
        arrayList.clear();
        jq4Var.M.b(jq4Var.L, jq4Var.h(), jq4Var);
        jq4Var.a = 0;
        jq4Var.V = false;
        jq4Var.y(jq4Var.L.b);
        if (jq4Var.V) {
            Iterator it = jq4Var.K.p.iterator();
            while (it.hasNext()) {
                ((qr4) it.next()).a();
            }
            nr4 nr4Var = jq4Var.M;
            nr4Var.H = false;
            nr4Var.I = false;
            nr4Var.O.g = false;
            nr4Var.u(0);
            wn4Var.g(jq4Var, false);
            return;
        }
        oj4.f(jq4Var, " did not call through to super.onAttach()");
    }

    public final int c() {
        fd3 fd3Var;
        jq4 jq4Var = this.c;
        if (jq4Var.K == null) {
            return jq4Var.a;
        }
        int i = this.e;
        int ordinal = jq4Var.d0.ordinal();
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
        if (jq4Var.E) {
            boolean z = jq4Var.F;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
            } else if (i2 < 4) {
                i = Math.min(i, jq4Var.a);
            } else {
                i = Math.min(i, 1);
            }
        }
        if (jq4Var.G && jq4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!jq4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = jq4Var.W;
        if (viewGroup != null) {
            jq4Var.p().I().getClass();
            Object tag = viewGroup.getTag(2131296663);
            if (tag instanceof fd3) {
                fd3Var = (fd3) tag;
            } else {
                fd3Var = new fd3(viewGroup);
                viewGroup.setTag(2131296663, fd3Var);
            }
            Iterator it = fd3Var.b.iterator();
            if (!it.hasNext()) {
                Iterator it2 = fd3Var.c.iterator();
                if (it2.hasNext()) {
                    ksa ksaVar = (ksa) it2.next();
                    throw null;
                }
            } else {
                ksa ksaVar2 = (ksa) it.next();
                throw null;
            }
        }
        if (jq4Var.x) {
            if (jq4Var.v()) {
                i = Math.min(i, 1);
            } else {
                i = Math.min(i, -1);
            }
        }
        if (jq4Var.X && jq4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (jq4Var.y) {
            i = Math.max(i, 3);
        }
        if (mr4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + jq4Var);
        }
        return i;
    }

    public final void d() {
        Bundle bundle;
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + jq4Var);
        }
        Bundle bundle2 = jq4Var.b;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!jq4Var.b0) {
            wn4 wn4Var = this.a;
            wn4Var.J(jq4Var, false);
            jq4Var.M.R();
            jq4Var.a = 1;
            jq4Var.V = false;
            jq4Var.e0.a(new Object());
            jq4Var.z(bundle);
            jq4Var.b0 = true;
            if (jq4Var.V) {
                jq4Var.e0.e(d56.ON_CREATE);
                wn4Var.i(jq4Var, false);
                return;
            }
            oj4.f(jq4Var, " did not call through to super.onCreate()");
            return;
        }
        jq4Var.a = 1;
        jq4Var.L();
    }

    public final void e() {
        Bundle bundle;
        String str;
        jq4 jq4Var = this.c;
        if (jq4Var.E) {
            return;
        }
        if (mr4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + jq4Var);
        }
        Bundle bundle2 = jq4Var.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater D = jq4Var.D(bundle);
        ViewGroup viewGroup2 = jq4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = jq4Var.P;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) jq4Var.K.x.b(i);
                    if (viewGroup == null) {
                        if (!jq4Var.H && !jq4Var.G) {
                            try {
                                str = jq4Var.K().getResources().getResourceName(jq4Var.P);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(jq4Var.P) + " (" + str + ") for fragment " + jq4Var);
                        }
                    } else if (!(viewGroup instanceof nq4)) {
                        as4 as4Var = bs4.a;
                        bs4.b(new rr4(jq4Var, "Attempting to add fragment " + jq4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        bs4.a(jq4Var).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + jq4Var + " for a container view with no id");
                }
            }
        }
        jq4Var.W = viewGroup;
        jq4Var.J(D, viewGroup, bundle);
        jq4Var.a = 2;
    }

    public final void f() {
        boolean z;
        boolean z2;
        jq4 o;
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + jq4Var);
        }
        boolean z3 = true;
        int i = 0;
        if (jq4Var.x && !jq4Var.v()) {
            z = true;
        } else {
            z = false;
        }
        nca ncaVar = this.b;
        if (z) {
            ncaVar.I(jq4Var.e, null);
        } else {
            pr4 pr4Var = (pr4) ncaVar.d;
            if (pr4Var.b.containsKey(jq4Var.e) && pr4Var.e) {
                z2 = pr4Var.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = jq4Var.n;
                if (str != null && (o = ncaVar.o(str)) != null && o.T) {
                    jq4Var.h = o;
                }
                jq4Var.a = 0;
                return;
            }
        }
        lq4 lq4Var = jq4Var.L;
        if (lq4Var != null) {
            z3 = ((pr4) ncaVar.d).f;
        } else {
            Context context = lq4Var.b;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || z3) {
            ((pr4) ncaVar.d).c(jq4Var, false);
        }
        jq4Var.M.l();
        jq4Var.e0.e(d56.ON_DESTROY);
        jq4Var.a = 0;
        jq4Var.V = false;
        jq4Var.b0 = false;
        jq4Var.A();
        if (jq4Var.V) {
            this.a.w(jq4Var, false);
            ArrayList s = ncaVar.s();
            int size = s.size();
            while (i < size) {
                Object obj = s.get(i);
                i++;
                zr4 zr4Var = (zr4) obj;
                if (zr4Var != null) {
                    jq4 jq4Var2 = zr4Var.c;
                    if (jq4Var.e.equals(jq4Var2.n)) {
                        jq4Var2.h = jq4Var;
                        jq4Var2.n = null;
                    }
                }
            }
            String str2 = jq4Var.n;
            if (str2 != null) {
                jq4Var.h = ncaVar.o(str2);
            }
            ncaVar.z(this);
            return;
        }
        oj4.f(jq4Var, " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + jq4Var);
        }
        jq4Var.M.u(1);
        jq4Var.a = 1;
        jq4Var.V = false;
        jq4Var.B();
        if (jq4Var.V) {
            fsa fsaVar = ((bd6) new du8(jq4Var.f(), bd6.d).j(bd6.class)).b;
            int i = fsaVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((ad6) fsaVar.b[i2]).j();
            }
            jq4Var.I = false;
            this.a.R(jq4Var, false);
            jq4Var.W = null;
            jq4Var.f0.i(null);
            jq4Var.F = false;
            return;
        }
        oj4.f(jq4Var, " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean z;
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + jq4Var);
        }
        jq4Var.a = -1;
        jq4Var.V = false;
        jq4Var.C();
        if (jq4Var.V) {
            nr4 nr4Var = jq4Var.M;
            if (!nr4Var.J) {
                nr4Var.l();
                jq4Var.M = new mr4();
            }
            this.a.G(jq4Var, false);
            jq4Var.a = -1;
            jq4Var.L = null;
            jq4Var.N = null;
            jq4Var.K = null;
            if (!jq4Var.x || jq4Var.v()) {
                pr4 pr4Var = (pr4) this.b.d;
                if (pr4Var.b.containsKey(jq4Var.e) && pr4Var.e) {
                    z = pr4Var.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            if (mr4.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + jq4Var);
            }
            jq4Var.s();
            return;
        }
        oj4.f(jq4Var, " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        jq4 jq4Var = this.c;
        if (jq4Var.E && jq4Var.F && !jq4Var.I) {
            if (mr4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + jq4Var);
            }
            Bundle bundle2 = jq4Var.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            jq4Var.J(jq4Var.D(bundle), null, bundle);
        }
    }

    public final void j() {
        nca ncaVar = this.b;
        boolean z = this.d;
        jq4 jq4Var = this.c;
        if (z) {
            if (mr4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + jq4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = jq4Var.a;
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
                                jq4Var.a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                jq4Var.a = 6;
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
                                jq4Var.a = 1;
                                continue;
                            case 2:
                                jq4Var.F = false;
                                jq4Var.a = 2;
                                continue;
                            case 3:
                                if (mr4.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + jq4Var);
                                }
                                jq4Var.a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                jq4Var.a = 5;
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
                    if (!z2 && i == -1 && jq4Var.x && !jq4Var.v()) {
                        if (mr4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + jq4Var);
                        }
                        ((pr4) ncaVar.d).c(jq4Var, true);
                        ncaVar.z(this);
                        if (mr4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + jq4Var);
                        }
                        jq4Var.s();
                    }
                    if (jq4Var.a0) {
                        mr4 mr4Var = jq4Var.K;
                        if (mr4Var != null && jq4Var.w && mr4.L(jq4Var)) {
                            mr4Var.G = true;
                        }
                        jq4Var.a0 = false;
                        jq4Var.M.o();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + jq4Var);
        }
        jq4Var.M.u(5);
        jq4Var.e0.e(d56.ON_PAUSE);
        jq4Var.a = 6;
        jq4Var.V = false;
        jq4Var.E();
        if (jq4Var.V) {
            this.a.H(jq4Var, false);
        } else {
            oj4.f(jq4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        jq4 jq4Var = this.c;
        Bundle bundle = jq4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (jq4Var.b.getBundle("savedInstanceState") == null) {
                jq4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                jq4Var.c = jq4Var.b.getSparseParcelableArray("viewState");
                jq4Var.d = jq4Var.b.getBundle("viewRegistryState");
                yr4 yr4Var = (yr4) jq4Var.b.getParcelable("state");
                if (yr4Var != null) {
                    jq4Var.n = yr4Var.y;
                    jq4Var.r = yr4Var.E;
                    jq4Var.Y = yr4Var.F;
                }
                if (!jq4Var.Y) {
                    jq4Var.X = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + jq4Var, e);
            }
        }
    }

    public final void m() {
        View view;
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + jq4Var);
        }
        iq4 iq4Var = jq4Var.Z;
        if (iq4Var == null) {
            view = null;
        } else {
            view = iq4Var.i;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        jq4Var.j().i = null;
        jq4Var.M.R();
        jq4Var.M.A(true);
        jq4Var.a = 7;
        jq4Var.V = false;
        jq4Var.F();
        if (jq4Var.V) {
            jq4Var.e0.e(d56.ON_RESUME);
            nr4 nr4Var = jq4Var.M;
            nr4Var.H = false;
            nr4Var.I = false;
            nr4Var.O.g = false;
            nr4Var.u(7);
            this.a.L(jq4Var, false);
            this.b.I(jq4Var.e, null);
            jq4Var.b = null;
            jq4Var.c = null;
            jq4Var.d = null;
            return;
        }
        oj4.f(jq4Var, " did not call through to super.onResume()");
    }

    public final void n() {
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + jq4Var);
        }
        jq4Var.M.R();
        jq4Var.M.A(true);
        jq4Var.a = 5;
        jq4Var.V = false;
        jq4Var.H();
        if (jq4Var.V) {
            jq4Var.e0.e(d56.ON_START);
            nr4 nr4Var = jq4Var.M;
            nr4Var.H = false;
            nr4Var.I = false;
            nr4Var.O.g = false;
            nr4Var.u(5);
            this.a.O(jq4Var, false);
            return;
        }
        oj4.f(jq4Var, " did not call through to super.onStart()");
    }

    public final void o() {
        boolean K = mr4.K(3);
        jq4 jq4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + jq4Var);
        }
        nr4 nr4Var = jq4Var.M;
        nr4Var.I = true;
        nr4Var.O.g = true;
        nr4Var.u(4);
        jq4Var.e0.e(d56.ON_STOP);
        jq4Var.a = 4;
        jq4Var.V = false;
        jq4Var.I();
        if (jq4Var.V) {
            this.a.P(jq4Var, false);
        } else {
            oj4.f(jq4Var, " did not call through to super.onStop()");
        }
    }

    public zr4(wn4 wn4Var, nca ncaVar, jq4 jq4Var) {
        this.a = wn4Var;
        this.b = ncaVar;
        this.c = jq4Var;
    }

    public zr4(wn4 wn4Var, nca ncaVar, jq4 jq4Var, Bundle bundle) {
        this.a = wn4Var;
        this.b = ncaVar;
        this.c = jq4Var;
        jq4Var.c = null;
        jq4Var.d = null;
        jq4Var.J = 0;
        jq4Var.F = false;
        jq4Var.w = false;
        jq4 jq4Var2 = jq4Var.h;
        jq4Var.n = jq4Var2 != null ? jq4Var2.e : null;
        jq4Var.h = null;
        jq4Var.b = bundle;
        jq4Var.f = bundle.getBundle("arguments");
    }
}
