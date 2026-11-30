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
public final class x8d implements d9d {
    public boolean E;
    public vj5 F;
    public boolean G;
    public boolean H;
    public final f0c I;
    public final ps J;
    public final rs5 K;
    public final f9d a;
    public final ReentrantLock b;
    public final Context c;
    public final g15 d;
    public ft2 e;
    public int f;
    public int n;
    public jna w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public x8d(f9d f9dVar, f0c f0cVar, ps psVar, g15 g15Var, rs5 rs5Var, ReentrantLock reentrantLock, Context context) {
        this.a = f9dVar;
        this.I = f0cVar;
        this.J = psVar;
        this.d = g15Var;
        this.K = rs5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void F0(int i) {
        g(new ft2(8, null, null));
    }

    @Override
    public final void H1() {
        f9d f9dVar = this.a;
        HashMap hashMap = f9dVar.i;
        ps psVar = f9dVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        ps psVar2 = this.J;
        Iterator it = ((ns) psVar2.keySet()).iterator();
        while (it.hasNext()) {
            yn ynVar = (yn) it.next();
            a15 a15Var = (a15) psVar.get(ynVar.b);
            vye.h(a15Var);
            boolean booleanValue = ((Boolean) psVar2.get(ynVar)).booleanValue();
            if (a15Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(ynVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(a15Var, new s8d(this, ynVar, booleanValue));
        }
        if (this.y) {
            f0c f0cVar = this.I;
            vye.h(f0cVar);
            rs5 rs5Var = this.K;
            vye.h(rs5Var);
            a9d a9dVar = f9dVar.o;
            f0cVar.h = Integer.valueOf(System.identityHashCode(a9dVar));
            w8d w8dVar = new w8d(this);
            this.w = (jna) rs5Var.a(this.c, a9dVar.h, f0cVar, (lna) f0cVar.f, w8dVar, w8dVar);
        }
        this.n = psVar.c;
        this.L.add(g9d.a.submit(new u8d(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void J(Bundle bundle) {
        if (i(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (j()) {
                d();
            }
        }
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                f9d f9dVar = this.a;
                ps psVar = f9dVar.f;
                this.n = psVar.c;
                Iterator it = ((ns) psVar.keySet()).iterator();
                while (it.hasNext()) {
                    wn wnVar = (wn) it.next();
                    if (f9dVar.i.containsKey(wnVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((a15) psVar.get(wnVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(g9d.a.submit(new u8d(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final jg0 c(jg0 jg0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        f9d f9dVar = this.a;
        f9dVar.a.lock();
        try {
            f9dVar.o.e();
            f9dVar.m = new r8d(f9dVar);
            f9dVar.m.H1();
            f9dVar.b.signalAll();
            f9dVar.a.unlock();
            g9d.a.execute(new pxa(this, (byte) 18));
            jna jnaVar = this.w;
            if (jnaVar != null) {
                if (this.G) {
                    vj5 vj5Var = this.F;
                    vye.h(vj5Var);
                    boolean z = this.H;
                    try {
                        fad fadVar = (fad) jnaVar.k();
                        Integer num = jnaVar.I;
                        vye.h(num);
                        int intValue = num.intValue();
                        Parcel c = fadVar.c();
                        s9d.c(c, vj5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        fadVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (wn wnVar : f9dVar.i.keySet()) {
                a15 a15Var = (a15) f9dVar.f.get(wnVar);
                vye.h(a15Var);
                a15Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            f9dVar.p.g1(bundle);
        } catch (Throwable th) {
            f9dVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.ft2 r3, defpackage.yn r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8d.e(ft2, yn, boolean):void");
    }

    public final void f() {
        this.y = false;
        f9d f9dVar = this.a;
        f9dVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            wn wnVar = (wn) it.next();
            HashMap hashMap = f9dVar.i;
            if (!hashMap.containsKey(wnVar)) {
                hashMap.put(wnVar, new ft2(17, null, null));
            }
        }
    }

    public final void g(ft2 ft2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!ft2Var.b());
        f9d f9dVar = this.a;
        f9dVar.h();
        f9dVar.p.w(ft2Var);
    }

    public final void h(boolean z) {
        jna jnaVar = this.w;
        if (jnaVar != null) {
            if (jnaVar.q() && z) {
                try {
                    fad fadVar = (fad) jnaVar.k();
                    Integer num = jnaVar.I;
                    vye.h(num);
                    int intValue = num.intValue();
                    Parcel c = fadVar.c();
                    c.writeInt(intValue);
                    fadVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            jnaVar.c();
            vye.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            a9d a9dVar = this.a.o;
            a9dVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(a9dVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(a9dVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(a9dVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) a9dVar.N.b).size());
            n9d n9dVar = a9dVar.d;
            if (n9dVar != null) {
                n9dVar.e("", null, printWriter, null);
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
            g(new ft2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        f9d f9dVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            a9d a9dVar = f9dVar.o;
            a9dVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(a9dVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(a9dVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(a9dVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) a9dVar.N.b).size());
            n9d n9dVar = a9dVar.d;
            if (n9dVar != null) {
                n9dVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new ft2(8, null, null));
            return false;
        }
        ft2 ft2Var = this.e;
        if (ft2Var != null) {
            f9dVar.n = this.f;
            g(ft2Var);
            return false;
        }
        return true;
    }

    @Override
    public final boolean m1() {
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

    @Override
    public final void x1(ft2 ft2Var, yn ynVar, boolean z) {
        if (i(1)) {
            e(ft2Var, ynVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void a() {
    }
}
