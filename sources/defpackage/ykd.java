package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
public final class ykd implements q65, r65 {
    public final k65 b;
    public final hp c;
    public final zob d;
    public final int i;
    public final mld j;
    public boolean k;
    public final t65 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public kv2 m = null;
    public int n = 0;

    public ykd(t65 t65Var, n65 n65Var) {
        this.o = t65Var;
        Looper looper = t65Var.y.getLooper();
        b57 a = n65Var.a();
        ewa ewaVar = ewa.a;
        eh4 eh4Var = new eh4((rt) a.b, null, (String) a.c, (String) a.d, ewaVar);
        k65 a2 = n65Var.d.a.a(n65Var.a, looper, eh4Var, n65Var.e, this, this);
        qz qzVar = n65Var.c;
        if (qzVar != null && (a2 instanceof rh0)) {
            a2.y = qzVar;
        } else {
            String str = n65Var.b;
            if (str != null && (a2 instanceof rh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = n65Var.f;
        this.d = new zob((byte) 9);
        this.i = n65Var.h;
        if (a2.w()) {
            Context context = t65Var.e;
            yj9 yj9Var = t65Var.y;
            b57 a3 = n65Var.a();
            this.j = new mld(context, yj9Var, new eh4((rt) a3.b, null, (String) a3.c, (String) a3.d, ewaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        k65 k65Var = this.b;
        t65 t65Var = this.o;
        saf.d(t65Var.y);
        this.m = null;
        i(kv2.f);
        if (this.k) {
            yj9 yj9Var = t65Var.y;
            hp hpVar = this.c;
            yj9Var.removeMessages(11, hpVar);
            t65Var.y.removeMessages(9, hpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            lld lldVar = ((kld) it.next()).a;
            if (j(lldVar.b) != null) {
                it.remove();
            } else {
                try {
                    lldVar.e.a.accept(k65Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    k65Var.d("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e) {
                    e = e;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e2) {
                    e = e2;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        d();
        h();
    }

    public final void b(int i) {
        saf.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        zob zobVar = this.d;
        zobVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        zobVar.C(new Status(20, sb.toString(), null, null), true);
        hp hpVar = this.c;
        t65 t65Var = this.o;
        yj9 yj9Var = t65Var.y;
        yj9Var.sendMessageDelayed(Message.obtain(yj9Var, 9, hpVar), 5000L);
        yj9 yj9Var2 = t65Var.y;
        yj9Var2.sendMessageDelayed(Message.obtain(yj9Var2, 11, hpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) t65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (kld kldVar : this.f.values()) {
            kldVar.getClass();
        }
    }

    public final boolean c(kv2 kv2Var) {
        synchronized (t65.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bmd bmdVar = (bmd) arrayList.get(i);
            if (this.b.q()) {
                if (e(bmdVar)) {
                    linkedList.remove(bmdVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(bmd bmdVar) {
        if (!(bmdVar instanceof gld)) {
            zob zobVar = this.d;
            k65 k65Var = this.b;
            bmdVar.c(zobVar, k65Var.w());
            try {
                bmdVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                k65Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        gld gldVar = (gld) bmdVar;
        vb4 j = j(gldVar.f(this));
        if (j == null) {
            zob zobVar2 = this.d;
            k65 k65Var2 = this.b;
            bmdVar.c(zobVar2, k65Var2.w());
            try {
                bmdVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                k65Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        j47.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        t65 t65Var = this.o;
        if (t65Var.E && gldVar.g(this)) {
            int h = gldVar.h(this);
            zkd zkdVar = new zkd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(zkdVar);
            if (indexOf >= 0) {
                zkd zkdVar2 = (zkd) arrayList.get(indexOf);
                t65Var.y.removeMessages(15, zkdVar2);
                t65Var.y.sendMessageDelayed(Message.obtain(t65Var.y, 15, zkdVar2), 5000L);
                return false;
            }
            arrayList.add(zkdVar);
            t65Var.y.sendMessageDelayed(Message.obtain(t65Var.y, 15, zkdVar), 5000L);
            t65Var.y.sendMessageDelayed(Message.obtain(t65Var.y, 16, zkdVar), 120000L);
            kv2 kv2Var = new kv2(1, 2, null, null, Integer.valueOf(h));
            if (!c(kv2Var)) {
                if (t65Var.g(kv2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    vu8.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            vu8.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        gldVar.b(new gnc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        saf.d(this.o.y);
        boolean z3 = true;
        if (status != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (runtimeException != null) {
            z3 = false;
        }
        if (z2 != z3) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                bmd bmdVar = (bmd) it.next();
                if (!z || bmdVar.a == 2) {
                    if (status != null) {
                        bmdVar.a(status);
                    } else {
                        bmdVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        vi6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        saf.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        t65 t65Var = this.o;
        yj9 yj9Var = t65Var.y;
        hp hpVar = this.c;
        yj9Var.removeMessages(12, hpVar);
        yj9 yj9Var2 = t65Var.y;
        yj9Var2.sendMessageDelayed(yj9Var2.obtainMessage(12, hpVar), t65Var.a);
    }

    public final void i(kv2 kv2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (p9f.a(kv2Var, kv2.f)) {
                    k65 k65Var = this.b;
                    if (!k65Var.q() || k65Var.g == null) {
                        nm4.j("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            xhc.e();
            return;
        }
        hashSet.clear();
    }

    public final vb4 j(vb4[] vb4VarArr) {
        vb4[] vb4VarArr2;
        if (vb4VarArr != null && vb4VarArr.length != 0) {
            a6f a6fVar = this.b.B;
            if (a6fVar == null) {
                vb4VarArr2 = null;
            } else {
                vb4VarArr2 = a6fVar.b;
            }
            if (vb4VarArr2 == null) {
                vb4VarArr2 = new vb4[0];
            }
            nxa nxaVar = new nxa(vb4VarArr2.length);
            for (vb4 vb4Var : vb4VarArr2) {
                nxaVar.put(vb4Var.a, Long.valueOf(vb4Var.b()));
            }
            for (vb4 vb4Var2 : vb4VarArr) {
                Long l = (Long) nxaVar.get(vb4Var2.a);
                if (l == null || l.longValue() < vb4Var2.b()) {
                    return vb4Var2;
                }
            }
        }
        return null;
    }

    public final void k(kv2 kv2Var) {
        saf.d(this.o.y);
        k65 k65Var = this.b;
        String name = k65Var.getClass().getName();
        String valueOf = String.valueOf(kv2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        k65Var.d(sb.toString());
        l(kv2Var, null);
    }

    public final void l(kv2 kv2Var, RuntimeException runtimeException) {
        cwa cwaVar;
        t65 t65Var = this.o;
        saf.d(t65Var.y);
        mld mldVar = this.j;
        if (mldVar != null && (cwaVar = mldVar.j) != null) {
            cwaVar.c();
        }
        saf.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) t65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(kv2Var);
        if ((this.b instanceof mmd) && kv2Var.b != 24) {
            t65Var.b = true;
            yj9 yj9Var = t65Var.y;
            yj9Var.sendMessageDelayed(yj9Var.obtainMessage(19), 300000L);
        }
        int i = kv2Var.b;
        if (i == 4) {
            g(t65.G);
        } else if (i == 25) {
            g(t65.d(this.c, kv2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = kv2Var;
            } else if (runtimeException != null) {
                saf.d(t65Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = t65Var.E;
                hp hpVar = this.c;
                if (z) {
                    f(t65.d(hpVar, kv2Var), null, true);
                    if (!linkedList.isEmpty() && !c(kv2Var) && !t65Var.g(kv2Var, this.i)) {
                        if (kv2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            yj9 yj9Var2 = t65Var.y;
                            yj9Var2.sendMessageDelayed(Message.obtain(yj9Var2, 9, hpVar), 5000L);
                            return;
                        }
                        g(t65.d(hpVar, kv2Var));
                        return;
                    }
                    return;
                }
                g(t65.d(hpVar, kv2Var));
            }
        }
    }

    public final void m(bmd bmdVar) {
        saf.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(bmdVar)) {
                h();
                return;
            } else {
                linkedList.add(bmdVar);
                return;
            }
        }
        linkedList.add(bmdVar);
        kv2 kv2Var = this.m;
        if (kv2Var != null && kv2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        t65 t65Var = this.o;
        saf.d(t65Var.y);
        Status status = t65.F;
        g(status);
        this.d.C(status, false);
        for (df6 df6Var : (df6[]) this.f.keySet().toArray(new df6[0])) {
            m(new wld(df6Var, new TaskCompletionSource()));
        }
        i(new kv2(4, null, null));
        if (this.b.q()) {
            t65Var.y.post(new uva(new oq9(this, (byte) 16), (byte) 23));
        }
    }

    public final void o() {
        t65 t65Var = this.o;
        saf.d(t65Var.y);
        k65 k65Var = this.b;
        if (!k65Var.q() && !k65Var.r()) {
            try {
                int A = t65Var.h.A(t65Var.e, k65Var);
                if (A != 0) {
                    kv2 kv2Var = new kv2(A, null, null);
                    String name = k65Var.getClass().getName();
                    String kv2Var2 = kv2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + kv2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(kv2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(kv2Var, null);
                    return;
                }
                ald aldVar = new ald(t65Var, k65Var, this.c);
                if (k65Var.w()) {
                    mld mldVar = this.j;
                    saf.h(mldVar);
                    cwa cwaVar = mldVar.j;
                    if (cwaVar != null) {
                        cwaVar.c();
                    }
                    eh4 eh4Var = mldVar.i;
                    eh4Var.h = Integer.valueOf(System.identityHashCode(mldVar));
                    oy5 oy5Var = mldVar.e;
                    Context context = mldVar.c;
                    yj9 yj9Var = mldVar.d;
                    mldVar.j = (cwa) oy5Var.a(context, yj9Var.getLooper(), eh4Var, (ewa) eh4Var.f, mldVar, mldVar);
                    mldVar.k = aldVar;
                    Set set = mldVar.f;
                    if (set != null && !set.isEmpty()) {
                        cwa cwaVar2 = mldVar.j;
                        cwaVar2.getClass();
                        cwaVar2.a(new qh0(cwaVar2));
                    } else {
                        yj9Var.post(new uva(mldVar));
                    }
                }
                try {
                    k65Var.a(aldVar);
                } catch (SecurityException e) {
                    l(new kv2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new kv2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        t65 t65Var = this.o;
        if (Looper.myLooper() == t65Var.y.getLooper()) {
            a();
            return;
        }
        t65Var.y.post(new uva(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(kv2 kv2Var) {
        l(kv2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        t65 t65Var = this.o;
        if (Looper.myLooper() == t65Var.y.getLooper()) {
            b(i);
            return;
        }
        t65Var.y.post(new pg0(this, i, (byte) 5));
    }
}
