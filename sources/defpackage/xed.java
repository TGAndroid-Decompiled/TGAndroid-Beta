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
public final class xed implements j45, k45 {
    public final c45 b;
    public final zo c;
    public final bec d;
    public final int i;
    public final lfd j;
    public boolean k;
    public final m45 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public wu2 m = null;
    public int n = 0;

    public xed(m45 m45Var, g45 g45Var) {
        this.o = m45Var;
        Looper looper = m45Var.y.getLooper();
        f27 a = g45Var.a();
        jsa jsaVar = jsa.a;
        ng4 ng4Var = new ng4((kt) a.b, null, (String) a.c, (String) a.d, jsaVar);
        c45 a2 = g45Var.d.a.a(g45Var.a, looper, ng4Var, g45Var.e, this, this);
        lz lzVar = g45Var.c;
        if (lzVar != null && (a2 instanceof kh0)) {
            a2.y = lzVar;
        } else {
            String str = g45Var.b;
            if (str != null && (a2 instanceof kh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = g45Var.f;
        this.d = new bec((byte) 7);
        this.i = g45Var.h;
        if (a2.w()) {
            Context context = m45Var.e;
            ag9 ag9Var = m45Var.y;
            f27 a3 = g45Var.a();
            this.j = new lfd(context, ag9Var, new ng4((kt) a3.b, null, (String) a3.c, (String) a3.d, jsaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        c45 c45Var = this.b;
        m45 m45Var = this.o;
        r4f.d(m45Var.y);
        this.m = null;
        i(wu2.f);
        if (this.k) {
            ag9 ag9Var = m45Var.y;
            zo zoVar = this.c;
            ag9Var.removeMessages(11, zoVar);
            m45Var.y.removeMessages(9, zoVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            kfd kfdVar = ((jfd) it.next()).a;
            if (j(kfdVar.b) != null) {
                it.remove();
            } else {
                try {
                    kfdVar.e.a.accept(c45Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    c45Var.d("DeadObjectException thrown while calling register listener method.");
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
        r4f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        bec becVar = this.d;
        becVar.getClass();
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
        becVar.y(new Status(20, sb.toString(), null, null), true);
        zo zoVar = this.c;
        m45 m45Var = this.o;
        ag9 ag9Var = m45Var.y;
        ag9Var.sendMessageDelayed(Message.obtain(ag9Var, 9, zoVar), 5000L);
        ag9 ag9Var2 = m45Var.y;
        ag9Var2.sendMessageDelayed(Message.obtain(ag9Var2, 11, zoVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) m45Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (jfd jfdVar : this.f.values()) {
            jfdVar.getClass();
        }
    }

    public final boolean c(wu2 wu2Var) {
        synchronized (m45.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            agd agdVar = (agd) arrayList.get(i);
            if (this.b.q()) {
                if (e(agdVar)) {
                    linkedList.remove(agdVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(agd agdVar) {
        if (!(agdVar instanceof ffd)) {
            bec becVar = this.d;
            c45 c45Var = this.b;
            agdVar.c(becVar, c45Var.w());
            try {
                agdVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                c45Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        ffd ffdVar = (ffd) agdVar;
        eb4 j = j(ffdVar.f(this));
        if (j == null) {
            bec becVar2 = this.d;
            c45 c45Var2 = this.b;
            agdVar.c(becVar2, c45Var2.w());
            try {
                agdVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                c45Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        ez6.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        m45 m45Var = this.o;
        if (m45Var.E && ffdVar.g(this)) {
            int h = ffdVar.h(this);
            yed yedVar = new yed(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(yedVar);
            if (indexOf >= 0) {
                yed yedVar2 = (yed) arrayList.get(indexOf);
                m45Var.y.removeMessages(15, yedVar2);
                m45Var.y.sendMessageDelayed(Message.obtain(m45Var.y, 15, yedVar2), 5000L);
                return false;
            }
            arrayList.add(yedVar);
            m45Var.y.sendMessageDelayed(Message.obtain(m45Var.y, 15, yedVar), 5000L);
            m45Var.y.sendMessageDelayed(Message.obtain(m45Var.y, 16, yedVar), 120000L);
            wu2 wu2Var = new wu2(1, 2, null, null, Integer.valueOf(h));
            if (!c(wu2Var)) {
                if (m45Var.g(wu2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    er8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            er8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        ffdVar.b(new aic(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        r4f.d(this.o.y);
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
                agd agdVar = (agd) it.next();
                if (!z || agdVar.a == 2) {
                    if (status != null) {
                        agdVar.a(status);
                    } else {
                        agdVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        eg6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        r4f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        m45 m45Var = this.o;
        ag9 ag9Var = m45Var.y;
        zo zoVar = this.c;
        ag9Var.removeMessages(12, zoVar);
        ag9 ag9Var2 = m45Var.y;
        ag9Var2.sendMessageDelayed(ag9Var2.obtainMessage(12, zoVar), m45Var.a);
    }

    public final void i(wu2 wu2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (o3f.a(wu2Var, wu2.f)) {
                    c45 c45Var = this.b;
                    if (!c45Var.q() || c45Var.g == null) {
                        ql4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            lec.d();
            return;
        }
        hashSet.clear();
    }

    public final eb4 j(eb4[] eb4VarArr) {
        eb4[] eb4VarArr2;
        if (eb4VarArr != null && eb4VarArr.length != 0) {
            zze zzeVar = this.b.B;
            if (zzeVar == null) {
                eb4VarArr2 = null;
            } else {
                eb4VarArr2 = zzeVar.b;
            }
            if (eb4VarArr2 == null) {
                eb4VarArr2 = new eb4[0];
            }
            kta ktaVar = new kta(eb4VarArr2.length);
            for (eb4 eb4Var : eb4VarArr2) {
                ktaVar.put(eb4Var.a, Long.valueOf(eb4Var.b()));
            }
            for (eb4 eb4Var2 : eb4VarArr) {
                Long l = (Long) ktaVar.get(eb4Var2.a);
                if (l == null || l.longValue() < eb4Var2.b()) {
                    return eb4Var2;
                }
            }
        }
        return null;
    }

    public final void k(wu2 wu2Var) {
        r4f.d(this.o.y);
        c45 c45Var = this.b;
        String name = c45Var.getClass().getName();
        String valueOf = String.valueOf(wu2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        c45Var.d(sb.toString());
        l(wu2Var, null);
    }

    public final void l(wu2 wu2Var, RuntimeException runtimeException) {
        hsa hsaVar;
        m45 m45Var = this.o;
        r4f.d(m45Var.y);
        lfd lfdVar = this.j;
        if (lfdVar != null && (hsaVar = lfdVar.j) != null) {
            hsaVar.c();
        }
        r4f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) m45Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(wu2Var);
        if ((this.b instanceof lgd) && wu2Var.b != 24) {
            m45Var.b = true;
            ag9 ag9Var = m45Var.y;
            ag9Var.sendMessageDelayed(ag9Var.obtainMessage(19), 300000L);
        }
        int i = wu2Var.b;
        if (i == 4) {
            g(m45.G);
        } else if (i == 25) {
            g(m45.d(this.c, wu2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = wu2Var;
            } else if (runtimeException != null) {
                r4f.d(m45Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = m45Var.E;
                zo zoVar = this.c;
                if (z) {
                    f(m45.d(zoVar, wu2Var), null, true);
                    if (!linkedList.isEmpty() && !c(wu2Var) && !m45Var.g(wu2Var, this.i)) {
                        if (wu2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            ag9 ag9Var2 = m45Var.y;
                            ag9Var2.sendMessageDelayed(Message.obtain(ag9Var2, 9, zoVar), 5000L);
                            return;
                        }
                        g(m45.d(zoVar, wu2Var));
                        return;
                    }
                    return;
                }
                g(m45.d(zoVar, wu2Var));
            }
        }
    }

    public final void m(agd agdVar) {
        r4f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(agdVar)) {
                h();
                return;
            } else {
                linkedList.add(agdVar);
                return;
            }
        }
        linkedList.add(agdVar);
        wu2 wu2Var = this.m;
        if (wu2Var != null && wu2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        m45 m45Var = this.o;
        r4f.d(m45Var.y);
        Status status = m45.F;
        g(status);
        this.d.y(status, false);
        for (mc6 mc6Var : (mc6[]) this.f.keySet().toArray(new mc6[0])) {
            m(new vfd(mc6Var, new TaskCompletionSource()));
        }
        i(new wu2(4, null, null));
        if (this.b.q()) {
            m45Var.y.post(new jra(new cp8(this, (byte) 28), (byte) 22));
        }
    }

    public final void o() {
        m45 m45Var = this.o;
        r4f.d(m45Var.y);
        c45 c45Var = this.b;
        if (!c45Var.q() && !c45Var.r()) {
            try {
                int w = m45Var.h.w(m45Var.e, c45Var);
                if (w != 0) {
                    wu2 wu2Var = new wu2(w, null, null);
                    String name = c45Var.getClass().getName();
                    String wu2Var2 = wu2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + wu2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(wu2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(wu2Var, null);
                    return;
                }
                zed zedVar = new zed(m45Var, c45Var, this.c);
                if (c45Var.w()) {
                    lfd lfdVar = this.j;
                    r4f.h(lfdVar);
                    hsa hsaVar = lfdVar.j;
                    if (hsaVar != null) {
                        hsaVar.c();
                    }
                    ng4 ng4Var = lfdVar.i;
                    ng4Var.h = Integer.valueOf(System.identityHashCode(lfdVar));
                    aw5 aw5Var = lfdVar.e;
                    Context context = lfdVar.c;
                    ag9 ag9Var = lfdVar.d;
                    lfdVar.j = (hsa) aw5Var.a(context, ag9Var.getLooper(), ng4Var, (jsa) ng4Var.f, lfdVar, lfdVar);
                    lfdVar.k = zedVar;
                    Set set = lfdVar.f;
                    if (set != null && !set.isEmpty()) {
                        hsa hsaVar2 = lfdVar.j;
                        hsaVar2.getClass();
                        hsaVar2.a(new jh0(hsaVar2));
                    } else {
                        ag9Var.post(new jra(lfdVar));
                    }
                }
                try {
                    c45Var.a(zedVar);
                } catch (SecurityException e) {
                    l(new wu2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new wu2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        m45 m45Var = this.o;
        if (Looper.myLooper() == m45Var.y.getLooper()) {
            a();
            return;
        }
        m45Var.y.post(new jra(this, (byte) 21));
    }

    @Override
    public final void onConnectionFailed(wu2 wu2Var) {
        l(wu2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        m45 m45Var = this.o;
        if (Looper.myLooper() == m45Var.y.getLooper()) {
            b(i);
            return;
        }
        m45Var.y.post(new jg0(this, i, (byte) 5));
    }
}
