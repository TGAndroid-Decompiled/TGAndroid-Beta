package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
public final class zgd implements fhd {
    public boolean E;
    public fp5 F;
    public boolean G;
    public boolean H;
    public final gh4 I;
    public final pt J;
    public final ay5 K;
    public final hhd a;
    public final ReentrantLock b;
    public final Context c;
    public final e65 d;
    public mv2 e;
    public int f;
    public int n;
    public iua w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public zgd(hhd hhdVar, gh4 gh4Var, pt ptVar, e65 e65Var, ay5 ay5Var, ReentrantLock reentrantLock, Context context) {
        this.a = hhdVar;
        this.I = gh4Var;
        this.J = ptVar;
        this.d = e65Var;
        this.K = ay5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void J0(int i) {
        f(new mv2(8, null, null));
    }

    @Override
    public final void O(Bundle bundle) {
        if (i(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (j()) {
                c();
            }
        }
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                hhd hhdVar = this.a;
                pt ptVar = hhdVar.f;
                this.n = ptVar.c;
                Iterator it = ((nt) ptVar.keySet()).iterator();
                while (it.hasNext()) {
                    yo yoVar = (yo) it.next();
                    if (hhdVar.i.containsKey(yoVar)) {
                        if (j()) {
                            c();
                        }
                    } else {
                        arrayList.add((y55) ptVar.get(yoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(ihd.a.submit(new wgd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    public final void c() {
        hhd hhdVar = this.a;
        hhdVar.a.lock();
        try {
            hhdVar.o.h();
            hhdVar.m = new tgd(hhdVar);
            hhdVar.m.x1();
            hhdVar.b.signalAll();
            hhdVar.a.unlock();
            ihd.a.execute(new aua(this, (byte) 20));
            iua iuaVar = this.w;
            if (iuaVar != null) {
                if (this.G) {
                    fp5 fp5Var = this.F;
                    j7f.h(fp5Var);
                    boolean z = this.H;
                    try {
                        hid hidVar = (hid) iuaVar.k();
                        Integer num = iuaVar.I;
                        j7f.h(num);
                        int intValue = num.intValue();
                        Parcel c = hidVar.c();
                        uhd.c(c, fp5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        hidVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (yo yoVar : hhdVar.i.keySet()) {
                y55 y55Var = (y55) hhdVar.f.get(yoVar);
                j7f.h(y55Var);
                y55Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            hhdVar.p.d(bundle);
        } catch (Throwable th) {
            hhdVar.a.unlock();
            throw th;
        }
    }

    @Override
    public final boolean c1() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(true);
        this.a.h();
        return true;
    }

    public final void d(defpackage.mv2 r3, defpackage.ap r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgd.d(mv2, ap, boolean):void");
    }

    public final void e() {
        this.y = false;
        hhd hhdVar = this.a;
        hhdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            yo yoVar = (yo) it.next();
            HashMap hashMap = hhdVar.i;
            if (!hashMap.containsKey(yoVar)) {
                hashMap.put(yoVar, new mv2(17, null, null));
            }
        }
    }

    public final void f(mv2 mv2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!mv2Var.b());
        hhd hhdVar = this.a;
        hhdVar.h();
        hhdVar.p.a(mv2Var);
    }

    @Override
    public final th0 g(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void h(boolean z) {
        iua iuaVar = this.w;
        if (iuaVar != null) {
            if (iuaVar.q() && z) {
                try {
                    hid hidVar = (hid) iuaVar.k();
                    Integer num = iuaVar.I;
                    j7f.h(num);
                    int intValue = num.intValue();
                    Parcel c = hidVar.c();
                    c.writeInt(intValue);
                    hidVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            iuaVar.c();
            j7f.h(this.I);
            this.F = null;
        }
    }

    @Override
    public final void h1(mv2 mv2Var, ap apVar, boolean z) {
        if (i(1)) {
            d(mv2Var, apVar, z);
            if (j()) {
                c();
            }
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            chd chdVar = this.a.o;
            chdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(chdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(chdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(chdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) chdVar.N.b).size());
            phd phdVar = chdVar.d;
            if (phdVar != null) {
                phdVar.d("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
            int i2 = this.n;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
            sb.append("mRemainingConnections=");
            sb.append(i2);
            Log.w("GACConnecting", sb.toString());
            String str2 = "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
            if (!this.h) {
                str = "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
            } else {
                str = "STEP_GETTING_REMOTE_SERVICE";
            }
            if (i != 0) {
                str2 = "STEP_GETTING_REMOTE_SERVICE";
            }
            StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 70);
            sb2.append("GoogleApiClient connecting is in step ");
            sb2.append(str);
            sb2.append(" but received callback for step ");
            sb2.append(str2);
            Log.e("GACConnecting", sb2.toString(), new Exception());
            f(new mv2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        hhd hhdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            chd chdVar = hhdVar.o;
            chdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(chdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(chdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(chdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) chdVar.N.b).size());
            phd phdVar = chdVar.d;
            if (phdVar != null) {
                phdVar.d("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            f(new mv2(8, null, null));
            return false;
        }
        mv2 mv2Var = this.e;
        if (mv2Var != null) {
            hhdVar.n = this.f;
            f(mv2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void x1() {
        hhd hhdVar = this.a;
        HashMap hashMap = hhdVar.i;
        pt ptVar = hhdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        pt ptVar2 = this.J;
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            y55 y55Var = (y55) ptVar.get(apVar.b);
            j7f.h(y55Var);
            boolean booleanValue = ((Boolean) ptVar2.get(apVar)).booleanValue();
            if (y55Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(apVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(y55Var, new ugd(this, apVar, booleanValue));
        }
        if (this.y) {
            gh4 gh4Var = this.I;
            j7f.h(gh4Var);
            ay5 ay5Var = this.K;
            j7f.h(ay5Var);
            chd chdVar = hhdVar.o;
            gh4Var.h = Integer.valueOf(System.identityHashCode(chdVar));
            ygd ygdVar = new ygd(this);
            this.w = (iua) ay5Var.a(this.c, chdVar.h, gh4Var, (kua) gh4Var.f, ygdVar, ygdVar);
        }
        this.n = ptVar.c;
        this.L.add(ihd.a.submit(new wgd(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void a() {
    }
}
