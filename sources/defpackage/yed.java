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
public final class yed implements efd {
    public boolean E;
    public io5 F;
    public boolean G;
    public boolean H;
    public final qg4 I;
    public final ot J;
    public final cx5 K;
    public final gfd a;
    public final ReentrantLock b;
    public final Context c;
    public final m55 d;
    public av2 e;
    public int f;
    public int n;
    public wsa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public yed(gfd gfdVar, qg4 qg4Var, ot otVar, m55 m55Var, cx5 cx5Var, ReentrantLock reentrantLock, Context context) {
        this.a = gfdVar;
        this.I = qg4Var;
        this.J = otVar;
        this.d = m55Var;
        this.K = cx5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void F0(int i) {
        g(new av2(8, null, null));
    }

    @Override
    public final void F1() {
        gfd gfdVar = this.a;
        HashMap hashMap = gfdVar.i;
        ot otVar = gfdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        ot otVar2 = this.J;
        Iterator it = ((mt) otVar2.keySet()).iterator();
        while (it.hasNext()) {
            zo zoVar = (zo) it.next();
            h55 h55Var = (h55) otVar.get(zoVar.b);
            f5f.h(h55Var);
            boolean booleanValue = ((Boolean) otVar2.get(zoVar)).booleanValue();
            if (h55Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(zoVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(h55Var, new ted(this, zoVar, booleanValue));
        }
        if (this.y) {
            qg4 qg4Var = this.I;
            f5f.h(qg4Var);
            cx5 cx5Var = this.K;
            f5f.h(cx5Var);
            bfd bfdVar = gfdVar.o;
            qg4Var.h = Integer.valueOf(System.identityHashCode(bfdVar));
            xed xedVar = new xed(this);
            this.w = (wsa) cx5Var.a(this.c, bfdVar.h, qg4Var, (ysa) qg4Var.f, xedVar, xedVar);
        }
        this.n = otVar.c;
        this.L.add(hfd.a.submit(new ved(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void I(Bundle bundle) {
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
                gfd gfdVar = this.a;
                ot otVar = gfdVar.f;
                this.n = otVar.c;
                Iterator it = ((mt) otVar.keySet()).iterator();
                while (it.hasNext()) {
                    xo xoVar = (xo) it.next();
                    if (gfdVar.i.containsKey(xoVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((h55) otVar.get(xoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(hfd.a.submit(new ved(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final th0 c(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        gfd gfdVar = this.a;
        gfdVar.a.lock();
        try {
            gfdVar.o.e();
            gfdVar.m = new sed(gfdVar);
            gfdVar.m.F1();
            gfdVar.b.signalAll();
            gfdVar.a.unlock();
            hfd.a.execute(new osa(this, (byte) 19));
            wsa wsaVar = this.w;
            if (wsaVar != null) {
                if (this.G) {
                    io5 io5Var = this.F;
                    f5f.h(io5Var);
                    boolean z = this.H;
                    try {
                        ggd ggdVar = (ggd) wsaVar.k();
                        Integer num = wsaVar.I;
                        f5f.h(num);
                        int intValue = num.intValue();
                        Parcel c = ggdVar.c();
                        tfd.c(c, io5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        ggdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (xo xoVar : gfdVar.i.keySet()) {
                h55 h55Var = (h55) gfdVar.f.get(xoVar);
                f5f.h(h55Var);
                h55Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            gfdVar.p.e1(bundle);
        } catch (Throwable th) {
            gfdVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.av2 r3, defpackage.zo r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yed.e(av2, zo, boolean):void");
    }

    public final void f() {
        this.y = false;
        gfd gfdVar = this.a;
        gfdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            xo xoVar = (xo) it.next();
            HashMap hashMap = gfdVar.i;
            if (!hashMap.containsKey(xoVar)) {
                hashMap.put(xoVar, new av2(17, null, null));
            }
        }
    }

    public final void g(av2 av2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!av2Var.b());
        gfd gfdVar = this.a;
        gfdVar.h();
        gfdVar.p.v(av2Var);
    }

    @Override
    public final boolean g1() {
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

    public final void h(boolean z) {
        wsa wsaVar = this.w;
        if (wsaVar != null) {
            if (wsaVar.q() && z) {
                try {
                    ggd ggdVar = (ggd) wsaVar.k();
                    Integer num = wsaVar.I;
                    f5f.h(num);
                    int intValue = num.intValue();
                    Parcel c = ggdVar.c();
                    c.writeInt(intValue);
                    ggdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            wsaVar.c();
            f5f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            bfd bfdVar = this.a.o;
            bfdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(bfdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(bfdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(bfdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) bfdVar.N.b).size());
            ofd ofdVar = bfdVar.d;
            if (ofdVar != null) {
                ofdVar.e("", null, printWriter, null);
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
            g(new av2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        gfd gfdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            bfd bfdVar = gfdVar.o;
            bfdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(bfdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(bfdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(bfdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) bfdVar.N.b).size());
            ofd ofdVar = bfdVar.d;
            if (ofdVar != null) {
                ofdVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new av2(8, null, null));
            return false;
        }
        av2 av2Var = this.e;
        if (av2Var != null) {
            gfdVar.n = this.f;
            g(av2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void r1(av2 av2Var, zo zoVar, boolean z) {
        if (i(1)) {
            e(av2Var, zoVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void a() {
    }
}
