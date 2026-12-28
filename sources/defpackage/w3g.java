package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
public final class w3g extends y75 implements i4g {
    public vob H;
    public final bu I;
    public Set J;
    public final ai4 K;
    public final bu L;
    public final ry5 M;
    public final yd3 N;
    public final ArrayList O;
    public Integer P;
    public final v37 Q;
    public final ReentrantLock b;
    public final n5g c;
    public j4g d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final u3g x;
    public final u75 y;

    public w3g(Context context, ReentrantLock reentrantLock, Looper looper, ai4 ai4Var, bu buVar, ArrayList arrayList, ArrayList arrayList2, bu buVar2, int i, ArrayList arrayList3) {
        u75 u75Var = u75.e;
        ry5 ry5Var = x4g.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new yd3();
        this.P = null;
        afe afeVar = new afe(this, (byte) 8);
        this.f = context;
        this.b = reentrantLock;
        this.c = new n5g(looper, afeVar);
        this.h = looper;
        int i2 = 0;
        this.x = new u3g(this, looper, (byte) 0);
        this.y = u75Var;
        this.e = -1;
        this.L = buVar;
        this.I = buVar2;
        this.O = arrayList3;
        this.Q = new v37((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            w75 w75Var = (w75) obj;
            n5g n5gVar = this.c;
            n5gVar.getClass();
            dvh.h(w75Var);
            synchronized (n5gVar.r) {
                ArrayList arrayList4 = n5gVar.b;
                if (arrayList4.contains(w75Var)) {
                    String valueOf = String.valueOf(w75Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(w75Var);
                }
            }
            if (n5gVar.a.c()) {
                gh9 gh9Var = n5gVar.n;
                gh9Var.sendMessage(gh9Var.obtainMessage(1, w75Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((x75) obj2);
        }
        this.K = ai4Var;
        this.M = ry5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            p75 p75Var = (p75) it.next();
            z2 |= p75Var.w();
            z3 |= p75Var instanceof l6g;
        }
        if (z2) {
            if (z3 && z) {
                return 2;
            }
            return 1;
        }
        return 3;
    }

    @Override
    public final void I(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        u75 u75Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        v3g v3gVar = new v3g(this);
                        u75Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        vob vobVar = new vob(v3gVar);
                        pe.w(applicationContext, vobVar, intentFilter, 2);
                        vobVar.b = applicationContext;
                        if (!o85.d(applicationContext)) {
                            v3gVar.a();
                            vobVar.b();
                            vobVar = null;
                        }
                        this.H = vobVar;
                    } catch (SecurityException unused) {
                    }
                }
                u3g u3gVar = this.x;
                u3gVar.sendMessageDelayed(u3gVar.obtainMessage(1), this.s);
                u3gVar.sendMessageDelayed(u3gVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(v37.f);
        }
        n5g n5gVar = this.c;
        gh9 gh9Var = n5gVar.n;
        if (Looper.myLooper() == gh9Var.getLooper()) {
            gh9Var.removeMessages(1);
            synchronized (n5gVar.r) {
                n5gVar.h = true;
                ArrayList arrayList = n5gVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = n5gVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    w75 w75Var = (w75) obj;
                    if (!n5gVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(w75Var)) {
                        w75Var.onConnectionSuspended(i);
                    }
                }
                n5gVar.c.clear();
                n5gVar.h = false;
            }
            n5gVar.e = false;
            n5gVar.f.incrementAndGet();
            if (i == 2) {
                j();
                return;
            }
            return;
        }
        vce.b("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final boolean a(h6g h6gVar) {
        j4g j4gVar = this.d;
        if (j4gVar != null && j4gVar.a(h6gVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void a0(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w3g.a0(android.os.Bundle):void");
    }

    @Override
    public final void b() {
        j4g j4gVar = this.d;
        if (j4gVar != null) {
            j4gVar.f();
        }
    }

    public final void c() {
        boolean z;
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.P;
            int i2 = 2;
            boolean z2 = false;
            if (i >= 0) {
                if (num != null) {
                    z = true;
                } else {
                    z = false;
                }
                dvh.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.P = Integer.valueOf(f(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            dvh.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    dvh.a(sb.toString(), z2);
                    i(i2);
                    j();
                    reentrantLock.unlock();
                }
            } else {
                i2 = intValue;
            }
            z2 = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            dvh.a(sb2.toString(), z2);
            i(i2);
            j();
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.Q.M();
            j4g j4gVar = this.d;
            if (j4gVar != null) {
                j4gVar.b();
            }
            Set<ve6> set = (Set) this.N.b;
            for (ve6 ve6Var : set) {
                ve6Var.b = null;
            }
            set.clear();
            LinkedList<ji0> linkedList = this.n;
            for (ji0 ji0Var : linkedList) {
                ji0Var.g.set(null);
                ji0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                n5g n5gVar = this.c;
                n5gVar.e = false;
                n5gVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final boolean e() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        u3g u3gVar = this.x;
        u3gVar.removeMessages(2);
        u3gVar.removeMessages(1);
        vob vobVar = this.H;
        if (vobVar != null) {
            vobVar.b();
            this.H = null;
        }
        return true;
    }

    public final void g() {
        this.b.lock();
        try {
            if (this.r) {
                j();
            }
        } finally {
            this.b.unlock();
        }
    }

    @Override
    public final void h(vu2 vu2Var) {
        boolean z;
        u75 u75Var = this.y;
        Context context = this.f;
        int i = vu2Var.b;
        u75Var.getClass();
        int i2 = o85.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = o85.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            n5g n5gVar = this.c;
            gh9 gh9Var = n5gVar.n;
            if (Looper.myLooper() == gh9Var.getLooper()) {
                gh9Var.removeMessages(1);
                synchronized (n5gVar.r) {
                    ArrayList arrayList = n5gVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = n5gVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        x75 x75Var = (x75) obj;
                        if (!n5gVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(x75Var)) {
                            x75Var.onConnectionFailed(vu2Var);
                        }
                    }
                }
                n5gVar.e = false;
                n5gVar.f.incrementAndGet();
                return;
            }
            vce.b("onConnectionFailure must only be called on the Handler thread");
        }
    }

    public final void i(int i) {
        String str;
        ReentrantLock reentrantLock;
        Integer num = this.P;
        if (num == null) {
            this.P = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int intValue = this.P.intValue();
            String str2 = "SIGN_IN_MODE_REQUIRED";
            if (intValue == 1) {
                str = "SIGN_IN_MODE_REQUIRED";
            } else if (intValue == 2) {
                str = "SIGN_IN_MODE_OPTIONAL";
            } else if (intValue == 3) {
                str = "SIGN_IN_MODE_NONE";
            } else {
                str = "UNKNOWN";
            }
            if (i != 1) {
                if (i == 2) {
                    str2 = "SIGN_IN_MODE_OPTIONAL";
                } else if (i == 3) {
                    str2 = "SIGN_IN_MODE_NONE";
                } else {
                    str2 = "UNKNOWN";
                }
            }
            StringBuilder sb = new StringBuilder(str.length() + str2.length() + 51);
            sb.append("Cannot use sign-in mode: ");
            sb.append(str2);
            sb.append(". Mode was already set to ");
            sb.append(str);
            throw new IllegalStateException(sb.toString());
        }
        if (this.d != null) {
            return;
        }
        bu buVar = this.I;
        Iterator it = ((ut) buVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            p75 p75Var = (p75) it.next();
            z |= p75Var.w();
            z2 |= p75Var instanceof l6g;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? wtaVar = new wta(0);
                ?? wtaVar2 = new wta(0);
                Iterator it2 = ((xt) buVar.entrySet()).iterator();
                p75 p75Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    p75 p75Var3 = (p75) entry.getValue();
                    p75 p75Var4 = p75Var3;
                    p75Var4.getClass();
                    if (true == (p75Var4 instanceof l6g)) {
                        p75Var2 = p75Var3;
                    }
                    if (p75Var3.w()) {
                        wtaVar.put((kp) entry.getKey(), p75Var3);
                    } else {
                        wtaVar2.put((kp) entry.getKey(), p75Var3);
                    }
                }
                dvh.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !wtaVar.isEmpty());
                ?? wtaVar3 = new wta(0);
                ?? wtaVar4 = new wta(0);
                bu buVar2 = this.L;
                Iterator it3 = ((zt) buVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    mp mpVar = (mp) it3.next();
                    kp kpVar = mpVar.b;
                    if (wtaVar.containsKey(kpVar)) {
                        wtaVar3.put(mpVar, (Boolean) buVar2.get(mpVar));
                    } else if (wtaVar2.containsKey(kpVar)) {
                        wtaVar4.put(mpVar, (Boolean) buVar2.get(mpVar));
                    } else {
                        vce.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    s5g s5gVar = (s5g) arrayList.get(i2);
                    mp mpVar2 = s5gVar.a;
                    if (wtaVar3.containsKey(mpVar2)) {
                        arrayList2.add(s5gVar);
                    } else if (wtaVar4.containsKey(mpVar2)) {
                        arrayList3.add(s5gVar);
                    } else {
                        vce.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new w5g(this.f, this, reentrantLock2, this.h, this.y, wtaVar, wtaVar2, this.K, this.M, p75Var2, arrayList2, arrayList3, wtaVar3, wtaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    buVar = buVar;
                } else {
                    vce.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                vce.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new b4g(this.f, this, reentrantLock, this.h, this.y, buVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        j4g j4gVar = this.d;
        dvh.h(j4gVar);
        j4gVar.d();
    }
}
