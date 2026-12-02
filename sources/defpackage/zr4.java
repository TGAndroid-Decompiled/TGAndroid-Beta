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
public abstract class zr4 implements ComponentCallbacks, View.OnCreateContextMenuListener, f76, unc, ji5, fz9 {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public ct4 K;
    public bs4 L;
    public zr4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public yr4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public w66 d0;
    public h76 e0;
    public Bundle f;
    public final sn7 f0;
    public gz9 g0;
    public zr4 h;
    public dy h0;
    public final ArrayList i0;
    public final wr4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public dt4 M = new ct4();
    public final boolean U = true;
    public boolean Y = true;

    public zr4() {
        new fw3(this, (byte) 8);
        this.d0 = w66.e;
        this.f0 = new sn7();
        this.i0 = new ArrayList();
        this.j0 = new wr4(this);
        r();
    }

    public void A() {
        this.V = true;
    }

    public void B() {
        this.V = true;
    }

    public void C() {
        this.V = true;
    }

    public LayoutInflater D(Bundle bundle) {
        bs4 bs4Var = this.L;
        if (bs4Var != null) {
            cs4 cs4Var = bs4Var.e;
            LayoutInflater cloneInContext = cs4Var.getLayoutInflater().cloneInContext(cs4Var);
            cloneInContext.setFactory2(this.M.f);
            return cloneInContext;
        }
        knb.g("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        return null;
    }

    public void E() {
        this.V = true;
    }

    public void F() {
        this.V = true;
    }

    public abstract void H();

    public abstract void I();

    public void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.M.R();
        this.I = true;
        f();
    }

    public final Context K() {
        Context n = n();
        if (n != null) {
            return n;
        }
        el4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.M.X(bundle);
            dt4 dt4Var = this.M;
            dt4Var.H = false;
            dt4Var.I = false;
            dt4Var.O.g = false;
            dt4Var.u(1);
        }
    }

    public final void M(int i, int i2, int i3, int i4) {
        if (this.Z == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        j().b = i;
        j().c = i2;
        j().d = i3;
        j().e = i4;
    }

    public final void N(Bundle bundle) {
        boolean P;
        ct4 ct4Var = this.K;
        if (ct4Var != null) {
            if (ct4Var == null) {
                P = false;
            } else {
                P = ct4Var.P();
            }
            if (P) {
                knb.g("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override
    public final snc c() {
        Application application = null;
        if (this.K != null) {
            gz9 gz9Var = this.g0;
            if (gz9Var == null) {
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
                if (application == null && ct4.K(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                gz9 gz9Var2 = new gz9(application, this, this.f);
                this.g0 = gz9Var2;
                return gz9Var2;
            }
            return gz9Var;
        }
        knb.g("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final qn7 d() {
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
        if (application == null && ct4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        qn7 qn7Var = new qn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) qn7Var.a;
        if (application != null) {
            linkedHashMap.put(rnc.I, application);
        }
        linkedHashMap.put(fod.a, this);
        linkedHashMap.put(fod.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(fod.c, bundle);
        }
        return qn7Var;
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
    public final tnc f() {
        if (this.K != null) {
            if (o() != 1) {
                HashMap hashMap = this.K.O.d;
                tnc tncVar = (tnc) hashMap.get(this.e);
                if (tncVar == null) {
                    tnc tncVar2 = new tnc();
                    hashMap.put(this.e, tncVar2);
                    return tncVar2;
                }
                return tncVar;
            }
            knb.g("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        knb.g("Can't access ViewModels from detached fragment");
        return null;
    }

    @Override
    public final ap g() {
        return (ap) this.h0.d;
    }

    public bue h() {
        return new qh3(this);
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
        printWriter.print(Integer.toHexString(this.O));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.P));
        printWriter.print(" mTag=");
        printWriter.println(this.Q);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.J);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.w);
        printWriter.print(" mRemoving=");
        printWriter.print(this.x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.E);
        printWriter.print(" mInLayout=");
        printWriter.println(this.F);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.R);
        printWriter.print(" mDetached=");
        printWriter.print(this.S);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.U);
        printWriter.print(" mHasMenu=");
        int i8 = 0;
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.T);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Y);
        if (this.K != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.K);
        }
        if (this.L != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.L);
        }
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.N);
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
        zr4 zr4Var = this.h;
        if (zr4Var == null) {
            ct4 ct4Var = this.K;
            if (ct4Var != null && (str2 = this.n) != null) {
                zr4Var = ct4Var.c.m(str2);
            } else {
                zr4Var = null;
            }
        }
        if (zr4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(zr4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        yr4 yr4Var = this.Z;
        if (yr4Var == null) {
            z = false;
        } else {
            z = yr4Var.a;
        }
        printWriter.println(z);
        yr4 yr4Var2 = this.Z;
        if (yr4Var2 == null) {
            i = 0;
        } else {
            i = yr4Var2.b;
        }
        if (i != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            yr4 yr4Var3 = this.Z;
            if (yr4Var3 == null) {
                i7 = 0;
            } else {
                i7 = yr4Var3.b;
            }
            printWriter.println(i7);
        }
        yr4 yr4Var4 = this.Z;
        if (yr4Var4 == null) {
            i2 = 0;
        } else {
            i2 = yr4Var4.c;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            yr4 yr4Var5 = this.Z;
            if (yr4Var5 == null) {
                i6 = 0;
            } else {
                i6 = yr4Var5.c;
            }
            printWriter.println(i6);
        }
        yr4 yr4Var6 = this.Z;
        if (yr4Var6 == null) {
            i3 = 0;
        } else {
            i3 = yr4Var6.d;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            yr4 yr4Var7 = this.Z;
            if (yr4Var7 == null) {
                i5 = 0;
            } else {
                i5 = yr4Var7.d;
            }
            printWriter.println(i5);
        }
        yr4 yr4Var8 = this.Z;
        if (yr4Var8 == null) {
            i4 = 0;
        } else {
            i4 = yr4Var8.e;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            yr4 yr4Var9 = this.Z;
            if (yr4Var9 != null) {
                i8 = yr4Var9.e;
            }
            printWriter.println(i8);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new em4(this, f()).j(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final yr4 j() {
        yr4 yr4Var = this.Z;
        if (yr4Var == null) {
            ?? obj = new Object();
            Object obj2 = k0;
            obj.f = obj2;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = null;
            this.Z = obj;
            return obj;
        }
        return yr4Var;
    }

    public final cs4 k() {
        bs4 bs4Var = this.L;
        if (bs4Var == null) {
            return null;
        }
        return (cs4) bs4Var.a;
    }

    public final ct4 l() {
        if (this.L != null) {
            return this.M;
        }
        el4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override
    public final h76 m() {
        return this.e0;
    }

    public final Context n() {
        bs4 bs4Var = this.L;
        if (bs4Var == null) {
            return null;
        }
        return bs4Var.b;
    }

    public final int o() {
        w66 w66Var = this.d0;
        if (w66Var != w66.b && this.N != null) {
            return Math.min(w66Var.ordinal(), this.N.o());
        }
        return w66Var.ordinal();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        cs4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            el4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override
    public final void onLowMemory() {
        this.V = true;
    }

    public final ct4 p() {
        ct4 ct4Var = this.K;
        if (ct4Var != null) {
            return ct4Var;
        }
        el4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new h76(this);
        this.h0 = new dy(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        wr4 wr4Var = this.j0;
        if (!arrayList.contains(wr4Var)) {
            if (this.a >= 0) {
                wr4Var.a();
            } else {
                arrayList.add(wr4Var);
            }
        }
    }

    public final void s() {
        r();
        this.c0 = this.e;
        this.e = UUID.randomUUID().toString();
        this.w = false;
        this.x = false;
        this.E = false;
        this.F = false;
        this.H = false;
        this.J = 0;
        this.K = null;
        this.M = new ct4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L != null) {
            ct4 p = p();
            if (p.C != null) {
                String str = this.e;
                ?? obj = new Object();
                obj.a = str;
                obj.b = i;
                p.F.addLast(obj);
                p.C.a(intent);
                return;
            }
            bs4 bs4Var = p.w;
            bs4Var.getClass();
            intent.getClass();
            if (i == -1) {
                bs4Var.b.startActivity(intent, null);
                return;
            } else {
                knb.g("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        el4.g(this, " not attached to Activity", "Fragment ");
    }

    public final boolean t() {
        if (this.L != null && this.w) {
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
        if (this.O != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.O));
        }
        if (this.Q != null) {
            sb.append(" tag=");
            sb.append(this.Q);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        boolean u;
        if (!this.R) {
            if (this.K != null) {
                zr4 zr4Var = this.N;
                if (zr4Var == null) {
                    u = false;
                } else {
                    u = zr4Var.u();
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
        if (this.J > 0) {
            return true;
        }
        return false;
    }

    public void w() {
        this.V = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (ct4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        Activity activity;
        this.V = true;
        bs4 bs4Var = this.L;
        if (bs4Var == null) {
            activity = null;
        } else {
            activity = bs4Var.a;
        }
        if (activity != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        dt4 dt4Var = this.M;
        if (dt4Var.v >= 1) {
            return;
        }
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
