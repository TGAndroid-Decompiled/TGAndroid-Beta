package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
public abstract class zt4 implements ComponentCallbacks, View.OnCreateContextMenuListener, da6, ref, dl5, a2a {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public bv4 N;
    public bu4 O;
    public zt4 Q;
    public int R;
    public int S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean Y;
    public ViewGroup Z;
    public boolean a0;
    public Bundle b;
    public SparseArray c;
    public yt4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public u96 g0;
    public zt4 h;
    public fa6 h0;
    public final hq7 i0;
    public b2a j0;
    public cz k0;
    public final ArrayList l0;
    public final wt4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public cv4 P = new bv4();
    public final boolean X = true;
    public boolean b0 = true;

    public zt4() {
        new qu3(this, (byte) 10);
        this.g0 = u96.e;
        this.i0 = new hq7();
        this.l0 = new ArrayList();
        this.m0 = new wt4(this);
        r();
    }

    public void A() {
        this.Y = true;
    }

    public void B() {
        this.Y = true;
    }

    public void C() {
        this.Y = true;
    }

    public LayoutInflater D(Bundle bundle) {
        bu4 bu4Var = this.O;
        if (bu4Var != null) {
            cu4 cu4Var = bu4Var.e;
            LayoutInflater cloneInContext = cu4Var.getLayoutInflater().cloneInContext(cu4Var);
            cloneInContext.setFactory2(this.P.f);
            return cloneInContext;
        }
        vce.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        return null;
    }

    public void E() {
        this.Y = true;
    }

    public void F() {
        this.Y = true;
    }

    public abstract void H();

    public abstract void I();

    public void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.P.R();
        this.L = true;
        f();
    }

    public final Context K() {
        Context n = n();
        if (n != null) {
            return n;
        }
        fn4.e(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.P.X(bundle);
            cv4 cv4Var = this.P;
            cv4Var.H = false;
            cv4Var.I = false;
            cv4Var.O.g = false;
            cv4Var.u(1);
        }
    }

    public final void M(int i, int i2, int i3, int i4) {
        if (this.c0 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        j().b = i;
        j().c = i2;
        j().d = i3;
        j().e = i4;
    }

    public final void N(Bundle bundle) {
        boolean P;
        bv4 bv4Var = this.N;
        if (bv4Var != null) {
            if (bv4Var == null) {
                P = false;
            } else {
                P = bv4Var.P();
            }
            if (P) {
                vce.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override
    public final oef c() {
        Application application = null;
        if (this.N != null) {
            b2a b2aVar = this.j0;
            if (b2aVar == null) {
                Context applicationContext = K().getApplicationContext();
                while (true) {
                    if (!(applicationContext instanceof ContextWrapper)) {
                        break;
                    } else if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    } else {
                        applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                    }
                }
                if (application == null && bv4.K(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                b2a b2aVar2 = new b2a(application, this, this.f);
                this.j0 = b2aVar2;
                return b2aVar2;
            }
            return b2aVar;
        }
        vce.b("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final fq7 d() {
        Application application;
        Context applicationContext = K().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        if (application == null && bv4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        fq7 fq7Var = new fq7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) fq7Var.a;
        if (application != null) {
            linkedHashMap.put(nef.e, application);
        }
        linkedHashMap.put(efg.a, this);
        linkedHashMap.put(efg.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(efg.c, bundle);
        }
        return fq7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return false;
        }
        return true;
    }

    @Override
    public final qef f() {
        if (this.N != null) {
            if (o() != 1) {
                HashMap hashMap = this.N.O.d;
                qef qefVar = (qef) hashMap.get(this.e);
                if (qefVar == null) {
                    qef qefVar2 = new qef();
                    hashMap.put(this.e, qefVar2);
                    return qefVar2;
                }
                return qefVar;
            }
            vce.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        vce.b("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final aq g() {
        return (aq) this.k0.d;
    }

    public amh h() {
        return new bj3(this);
    }

    public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.R));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.S));
        printWriter.print(" mTag=");
        printWriter.println(this.T);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.M);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.w);
        printWriter.print(" mRemoving=");
        printWriter.print(this.x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.H);
        printWriter.print(" mInLayout=");
        printWriter.println(this.I);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.U);
        printWriter.print(" mDetached=");
        printWriter.print(this.V);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.X);
        printWriter.print(" mHasMenu=");
        int i8 = 0;
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.W);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.b0);
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.N);
        }
        if (this.O != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.O);
        }
        if (this.Q != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.Q);
        }
        if (this.f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        zt4 zt4Var = this.h;
        if (zt4Var == null) {
            bv4 bv4Var = this.N;
            if (bv4Var != null && (str2 = this.n) != null) {
                zt4Var = bv4Var.c.m(str2);
            } else {
                zt4Var = null;
            }
        }
        if (zt4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(zt4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        yt4 yt4Var = this.c0;
        if (yt4Var == null) {
            z = false;
        } else {
            z = yt4Var.a;
        }
        printWriter.println(z);
        yt4 yt4Var2 = this.c0;
        if (yt4Var2 == null) {
            i = 0;
        } else {
            i = yt4Var2.b;
        }
        if (i != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            yt4 yt4Var3 = this.c0;
            if (yt4Var3 == null) {
                i7 = 0;
            } else {
                i7 = yt4Var3.b;
            }
            printWriter.println(i7);
        }
        yt4 yt4Var4 = this.c0;
        if (yt4Var4 == null) {
            i2 = 0;
        } else {
            i2 = yt4Var4.c;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            yt4 yt4Var5 = this.c0;
            if (yt4Var5 == null) {
                i6 = 0;
            } else {
                i6 = yt4Var5.c;
            }
            printWriter.println(i6);
        }
        yt4 yt4Var6 = this.c0;
        if (yt4Var6 == null) {
            i3 = 0;
        } else {
            i3 = yt4Var6.d;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            yt4 yt4Var7 = this.c0;
            if (yt4Var7 == null) {
                i5 = 0;
            } else {
                i5 = yt4Var7.d;
            }
            printWriter.println(i5);
        }
        yt4 yt4Var8 = this.c0;
        if (yt4Var8 == null) {
            i4 = 0;
        } else {
            i4 = yt4Var8.e;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            yt4 yt4Var9 = this.c0;
            if (yt4Var9 != null) {
                i8 = yt4Var9.e;
            }
            printWriter.println(i8);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new jf4(this, f()).H(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final yt4 j() {
        yt4 yt4Var = this.c0;
        if (yt4Var == null) {
            ?? obj = new Object();
            Object obj2 = n0;
            obj.f = obj2;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = null;
            this.c0 = obj;
            return obj;
        }
        return yt4Var;
    }

    public final cu4 k() {
        bu4 bu4Var = this.O;
        if (bu4Var == null) {
            return null;
        }
        return (cu4) bu4Var.a;
    }

    public final bv4 l() {
        if (this.O != null) {
            return this.P;
        }
        fn4.e(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override
    public final fa6 m() {
        return this.h0;
    }

    public final Context n() {
        bu4 bu4Var = this.O;
        if (bu4Var == null) {
            return null;
        }
        return bu4Var.b;
    }

    public final int o() {
        u96 u96Var = this.g0;
        if (u96Var != u96.b && this.Q != null) {
            return Math.min(u96Var.ordinal(), this.Q.o());
        }
        return u96Var.ordinal();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        cu4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            fn4.e(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override
    public final void onLowMemory() {
        this.Y = true;
    }

    public final bv4 p() {
        bv4 bv4Var = this.N;
        if (bv4Var != null) {
            return bv4Var;
        }
        fn4.e(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new fa6(this);
        this.k0 = new cz(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        wt4 wt4Var = this.m0;
        if (!arrayList.contains(wt4Var)) {
            if (this.a >= 0) {
                wt4Var.a();
            } else {
                arrayList.add(wt4Var);
            }
        }
    }

    public final void s() {
        r();
        this.f0 = this.e;
        this.e = UUID.randomUUID().toString();
        this.w = false;
        this.x = false;
        this.H = false;
        this.I = false;
        this.K = false;
        this.M = 0;
        this.N = null;
        this.P = new bv4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O != null) {
            bv4 p = p();
            if (p.C != null) {
                String str = this.e;
                ?? obj = new Object();
                obj.a = str;
                obj.b = i;
                p.F.addLast(obj);
                p.C.a(intent);
                return;
            }
            bu4 bu4Var = p.w;
            bu4Var.getClass();
            intent.getClass();
            if (i == -1) {
                bu4Var.b.startActivity(intent, null);
                return;
            } else {
                vce.b("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        fn4.e(this, " not attached to Activity", "Fragment ");
    }

    public final boolean t() {
        if (this.O != null && this.w) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.R != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.R));
        }
        if (this.T != null) {
            sb.append(" tag=");
            sb.append(this.T);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        boolean u;
        if (!this.U) {
            if (this.N != null) {
                zt4 zt4Var = this.Q;
                if (zt4Var == null) {
                    u = false;
                } else {
                    u = zt4Var.u();
                }
                if (u) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean v() {
        if (this.M > 0) {
            return true;
        }
        return false;
    }

    public void w() {
        this.Y = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (bv4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        Activity activity;
        this.Y = true;
        bu4 bu4Var = this.O;
        if (bu4Var == null) {
            activity = null;
        } else {
            activity = bu4Var.a;
        }
        if (activity != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        cv4 cv4Var = this.P;
        if (cv4Var.v >= 1) {
            return;
        }
        cv4Var.H = false;
        cv4Var.I = false;
        cv4Var.O.g = false;
        cv4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
