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
public final class xsd extends dc5 implements jtd {
    public tzb H;
    public final ru I;
    public Set J;
    public final yl4 K;
    public final ru L;
    public final k46 M;
    public final mo4 N;
    public final ArrayList O;
    public Integer P;
    public final la7 Q;
    public final ReentrantLock b;
    public final oud c;
    public ktd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final vsd x;
    public final zb5 y;

    public xsd(Context context, ReentrantLock reentrantLock, Looper looper, yl4 yl4Var, ru ruVar, ArrayList arrayList, ArrayList arrayList2, ru ruVar2, int i, ArrayList arrayList3) {
        zb5 zb5Var = zb5.e;
        k46 k46Var = ytd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new mo4((byte) 13);
        this.P = null;
        ?? obj = new Object();
        obj.a = this;
        this.f = context;
        this.b = reentrantLock;
        this.c = new oud(looper, obj);
        this.h = looper;
        int i2 = 0;
        this.x = new vsd(this, looper, (byte) 0);
        this.y = zb5Var;
        this.e = -1;
        this.L = ruVar;
        this.I = ruVar2;
        this.O = arrayList3;
        this.Q = new la7((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            bc5 bc5Var = (bc5) obj2;
            oud oudVar = this.c;
            oudVar.getClass();
            rjf.h(bc5Var);
            synchronized (oudVar.r) {
                ArrayList arrayList4 = oudVar.b;
                if (arrayList4.contains(bc5Var)) {
                    String valueOf = String.valueOf(bc5Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(bc5Var);
                }
            }
            if (oudVar.a.a()) {
                rp9 rp9Var = oudVar.n;
                rp9Var.sendMessage(rp9Var.obtainMessage(1, bc5Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            this.c.a((cc5) obj3);
        }
        this.K = yl4Var;
        this.M = k46Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            vb5 vb5Var = (vb5) it.next();
            z2 |= vb5Var.w();
            z3 |= vb5Var instanceof nvd;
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
    public final void O(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xsd.O(android.os.Bundle):void");
    }

    @Override
    public final boolean a(jvd jvdVar) {
        ktd ktdVar = this.d;
        if (ktdVar != null && ktdVar.a(jvdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        ktd ktdVar = this.d;
        if (ktdVar != null) {
            ktdVar.f();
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
                rjf.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.P = Integer.valueOf(g(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            rjf.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    rjf.a(sb.toString(), z2);
                    i(i2);
                    k();
                    reentrantLock.unlock();
                }
            } else {
                i2 = intValue;
            }
            z2 = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            rjf.a(sb2.toString(), z2);
            i(i2);
            k();
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.Q.U();
            ktd ktdVar = this.d;
            if (ktdVar != null) {
                ktdVar.d();
            }
            Set<el6> set = (Set) this.N.b;
            for (el6 el6Var : set) {
                el6Var.b = null;
            }
            set.clear();
            LinkedList<fj0> linkedList = this.n;
            for (fj0 fj0Var : linkedList) {
                fj0Var.g.set(null);
                fj0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                oud oudVar = this.c;
                oudVar.e = false;
                oudVar.f.incrementAndGet();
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
        vsd vsdVar = this.x;
        vsdVar.removeMessages(2);
        vsdVar.removeMessages(1);
        tzb tzbVar = this.H;
        if (tzbVar != null) {
            tzbVar.b();
            this.H = null;
        }
        return true;
    }

    @Override
    public final void f(tx2 tx2Var) {
        boolean z;
        zb5 zb5Var = this.y;
        Context context = this.f;
        int i = tx2Var.b;
        zb5Var.getClass();
        int i2 = uc5.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = uc5.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            oud oudVar = this.c;
            rp9 rp9Var = oudVar.n;
            if (Looper.myLooper() == rp9Var.getLooper()) {
                rp9Var.removeMessages(1);
                synchronized (oudVar.r) {
                    ArrayList arrayList = oudVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = oudVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        cc5 cc5Var = (cc5) obj;
                        if (!oudVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(cc5Var)) {
                            cc5Var.onConnectionFailed(tx2Var);
                        }
                    }
                }
                oudVar.e = false;
                oudVar.f.incrementAndGet();
                return;
            }
            qac.g("onConnectionFailure must only be called on the Handler thread");
        }
    }

    public final void h() {
        this.b.lock();
        try {
            if (this.r) {
                k();
            }
        } finally {
            this.b.unlock();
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
        ru ruVar = this.I;
        Iterator it = ((ku) ruVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            vb5 vb5Var = (vb5) it.next();
            z |= vb5Var.w();
            z2 |= vb5Var instanceof nvd;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? f4bVar = new f4b(0);
                ?? f4bVar2 = new f4b(0);
                Iterator it2 = ((nu) ruVar.entrySet()).iterator();
                vb5 vb5Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    vb5 vb5Var3 = (vb5) entry.getValue();
                    vb5 vb5Var4 = vb5Var3;
                    vb5Var4.getClass();
                    if (true == (vb5Var4 instanceof nvd)) {
                        vb5Var2 = vb5Var3;
                    }
                    if (vb5Var3.w()) {
                        f4bVar.put((zp) entry.getKey(), vb5Var3);
                    } else {
                        f4bVar2.put((zp) entry.getKey(), vb5Var3);
                    }
                }
                rjf.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !f4bVar.isEmpty());
                ?? f4bVar3 = new f4b(0);
                ?? f4bVar4 = new f4b(0);
                ru ruVar2 = this.L;
                Iterator it3 = ((pu) ruVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    bq bqVar = (bq) it3.next();
                    zp zpVar = bqVar.b;
                    if (f4bVar.containsKey(zpVar)) {
                        f4bVar3.put(bqVar, (Boolean) ruVar2.get(bqVar));
                    } else if (f4bVar2.containsKey(zpVar)) {
                        f4bVar4.put(bqVar, (Boolean) ruVar2.get(bqVar));
                    } else {
                        qac.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tud tudVar = (tud) arrayList.get(i2);
                    bq bqVar2 = tudVar.a;
                    if (f4bVar3.containsKey(bqVar2)) {
                        arrayList2.add(tudVar);
                    } else if (f4bVar4.containsKey(bqVar2)) {
                        arrayList3.add(tudVar);
                    } else {
                        qac.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new xud(this.f, this, reentrantLock2, this.h, this.y, f4bVar, f4bVar2, this.K, this.M, vb5Var2, arrayList2, arrayList3, f4bVar3, f4bVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    ruVar = ruVar;
                } else {
                    qac.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                qac.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new ctd(this.f, this, reentrantLock, this.h, this.y, ruVar, this.K, this.L, this.M, arrayList, this);
    }

    @Override
    public final void j(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        zb5 zb5Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        wsd wsdVar = new wsd(this);
                        zb5Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        tzb tzbVar = new tzb(wsdVar);
                        ue.w(applicationContext, tzbVar, intentFilter, 2);
                        tzbVar.b = applicationContext;
                        if (!uc5.d(applicationContext)) {
                            wsdVar.a();
                            tzbVar.b();
                            tzbVar = null;
                        }
                        this.H = tzbVar;
                    } catch (SecurityException unused) {
                    }
                }
                vsd vsdVar = this.x;
                vsdVar.sendMessageDelayed(vsdVar.obtainMessage(1), this.s);
                vsdVar.sendMessageDelayed(vsdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(la7.f);
        }
        oud oudVar = this.c;
        rp9 rp9Var = oudVar.n;
        if (Looper.myLooper() == rp9Var.getLooper()) {
            rp9Var.removeMessages(1);
            synchronized (oudVar.r) {
                oudVar.h = true;
                ArrayList arrayList = oudVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = oudVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    bc5 bc5Var = (bc5) obj;
                    if (!oudVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(bc5Var)) {
                        bc5Var.onConnectionSuspended(i);
                    }
                }
                oudVar.c.clear();
                oudVar.h = false;
            }
            oudVar.e = false;
            oudVar.f.incrementAndGet();
            if (i == 2) {
                k();
                return;
            }
            return;
        }
        qac.g("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    public final void k() {
        this.c.e = true;
        ktd ktdVar = this.d;
        rjf.h(ktdVar);
        ktdVar.b();
    }
}
