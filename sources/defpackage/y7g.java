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
public final class y7g implements x75, y75 {
    public final q75 b;
    public final tp c;
    public final uk9 d;
    public final int i;
    public final m8g j;
    public boolean k;
    public final a85 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public wu2 m = null;
    public int n = 0;

    public y7g(a85 a85Var, u75 u75Var) {
        this.o = a85Var;
        Looper looper = a85Var.y.getLooper();
        cl2 a = u75Var.a();
        iua iuaVar = iua.a;
        bi4 bi4Var = new bi4((du) a.b, null, (String) a.c, (String) a.d, iuaVar);
        q75 a2 = u75Var.d.a.a(u75Var.a, looper, bi4Var, u75Var.e, this, this);
        g00 g00Var = u75Var.c;
        if (g00Var != null && (a2 instanceof hi0)) {
            a2.y = g00Var;
        } else {
            String str = u75Var.b;
            if (str != null && (a2 instanceof hi0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = u75Var.f;
        this.d = new uk9((byte) 18);
        this.i = u75Var.h;
        if (a2.w()) {
            Context context = a85Var.e;
            yi9 yi9Var = a85Var.y;
            cl2 a3 = u75Var.a();
            this.j = new m8g(context, yi9Var, new bi4((du) a3.b, null, (String) a3.c, (String) a3.d, iuaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        q75 q75Var = this.b;
        a85 a85Var = this.o;
        ryh.d(a85Var.y);
        this.m = null;
        i(wu2.f);
        if (this.k) {
            yi9 yi9Var = a85Var.y;
            tp tpVar = this.c;
            yi9Var.removeMessages(11, tpVar);
            a85Var.y.removeMessages(9, tpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            l8g l8gVar = ((k8g) it.next()).a;
            if (j(l8gVar.b) != null) {
                it.remove();
            } else {
                try {
                    l8gVar.e.a.accept(q75Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    q75Var.d("DeadObjectException thrown while calling register listener method.");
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
        ryh.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        uk9 uk9Var = this.d;
        uk9Var.getClass();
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
        uk9Var.R0(new Status(20, sb.toString(), null, null), true);
        tp tpVar = this.c;
        a85 a85Var = this.o;
        yi9 yi9Var = a85Var.y;
        yi9Var.sendMessageDelayed(Message.obtain(yi9Var, 9, tpVar), 5000L);
        yi9 yi9Var2 = a85Var.y;
        yi9Var2.sendMessageDelayed(Message.obtain(yi9Var2, 11, tpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) a85Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (k8g k8gVar : this.f.values()) {
            k8gVar.getClass();
        }
    }

    public final boolean c(wu2 wu2Var) {
        synchronized (a85.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            b9g b9gVar = (b9g) arrayList.get(i);
            if (this.b.q()) {
                if (e(b9gVar)) {
                    linkedList.remove(b9gVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(b9g b9gVar) {
        if (!(b9gVar instanceof g8g)) {
            uk9 uk9Var = this.d;
            q75 q75Var = this.b;
            b9gVar.c(uk9Var, q75Var.w());
            try {
                b9gVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                q75Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        g8g g8gVar = (g8g) b9gVar;
        tc4 j = j(g8gVar.f(this));
        if (j == null) {
            uk9 uk9Var2 = this.d;
            q75 q75Var2 = this.b;
            b9gVar.c(uk9Var2, q75Var2.w());
            try {
                b9gVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                q75Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        zt6.x(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        a85 a85Var = this.o;
        if (a85Var.H && g8gVar.g(this)) {
            int h = g8gVar.h(this);
            z7g z7gVar = new z7g(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(z7gVar);
            if (indexOf >= 0) {
                z7g z7gVar2 = (z7g) arrayList.get(indexOf);
                a85Var.y.removeMessages(15, z7gVar2);
                a85Var.y.sendMessageDelayed(Message.obtain(a85Var.y, 15, z7gVar2), 5000L);
                return false;
            }
            arrayList.add(z7gVar);
            a85Var.y.sendMessageDelayed(Message.obtain(a85Var.y, 15, z7gVar), 5000L);
            a85Var.y.sendMessageDelayed(Message.obtain(a85Var.y, 16, z7gVar), 120000L);
            wu2 wu2Var = new wu2(1, 2, null, null, Integer.valueOf(h));
            if (!c(wu2Var)) {
                if (a85Var.g(wu2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    nu8.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            nu8.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        g8gVar.b(new b9f(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        ryh.d(this.o.y);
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
                b9g b9gVar = (b9g) it.next();
                if (!z || b9gVar.a == 2) {
                    if (status != null) {
                        b9gVar.a(status);
                    } else {
                        b9gVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        ej6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        ryh.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        a85 a85Var = this.o;
        yi9 yi9Var = a85Var.y;
        tp tpVar = this.c;
        yi9Var.removeMessages(12, tpVar);
        yi9 yi9Var2 = a85Var.y;
        yi9Var2.sendMessageDelayed(yi9Var2.obtainMessage(12, tpVar), a85Var.a);
    }

    public final void i(wu2 wu2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (kxh.a(wu2Var, wu2.f)) {
                    q75 q75Var = this.b;
                    if (!q75Var.q() || q75Var.g == null) {
                        gn4.h("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            cze.e();
            return;
        }
        hashSet.clear();
    }

    public final tc4 j(tc4[] tc4VarArr) {
        tc4[] tc4VarArr2;
        if (tc4VarArr != null && tc4VarArr.length != 0) {
            ssh sshVar = this.b.B;
            if (sshVar == null) {
                tc4VarArr2 = null;
            } else {
                tc4VarArr2 = sshVar.b;
            }
            if (tc4VarArr2 == null) {
                tc4VarArr2 = new tc4[0];
            }
            qva qvaVar = new qva(tc4VarArr2.length);
            for (tc4 tc4Var : tc4VarArr2) {
                qvaVar.put(tc4Var.a, Long.valueOf(tc4Var.b()));
            }
            for (tc4 tc4Var2 : tc4VarArr) {
                Long l = (Long) qvaVar.get(tc4Var2.a);
                if (l == null || l.longValue() < tc4Var2.b()) {
                    return tc4Var2;
                }
            }
        }
        return null;
    }

    public final void k(wu2 wu2Var) {
        ryh.d(this.o.y);
        q75 q75Var = this.b;
        String name = q75Var.getClass().getName();
        String valueOf = String.valueOf(wu2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        q75Var.d(sb.toString());
        l(wu2Var, null);
    }

    public final void l(wu2 wu2Var, RuntimeException runtimeException) {
        gua guaVar;
        a85 a85Var = this.o;
        ryh.d(a85Var.y);
        m8g m8gVar = this.j;
        if (m8gVar != null && (guaVar = m8gVar.j) != null) {
            guaVar.c();
        }
        ryh.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) a85Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(wu2Var);
        if ((this.b instanceof n9g) && wu2Var.b != 24) {
            a85Var.b = true;
            yi9 yi9Var = a85Var.y;
            yi9Var.sendMessageDelayed(yi9Var.obtainMessage(19), 300000L);
        }
        int i = wu2Var.b;
        if (i == 4) {
            g(a85.J);
        } else if (i == 25) {
            g(a85.d(this.c, wu2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = wu2Var;
            } else if (runtimeException != null) {
                ryh.d(a85Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = a85Var.H;
                tp tpVar = this.c;
                if (z) {
                    f(a85.d(tpVar, wu2Var), null, true);
                    if (!linkedList.isEmpty() && !c(wu2Var) && !a85Var.g(wu2Var, this.i)) {
                        if (wu2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            yi9 yi9Var2 = a85Var.y;
                            yi9Var2.sendMessageDelayed(Message.obtain(yi9Var2, 9, tpVar), 5000L);
                            return;
                        }
                        g(a85.d(tpVar, wu2Var));
                        return;
                    }
                    return;
                }
                g(a85.d(tpVar, wu2Var));
            }
        }
    }

    public final void m(b9g b9gVar) {
        ryh.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(b9gVar)) {
                h();
                return;
            } else {
                linkedList.add(b9gVar);
                return;
            }
        }
        linkedList.add(b9gVar);
        wu2 wu2Var = this.m;
        if (wu2Var != null && wu2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        a85 a85Var = this.o;
        ryh.d(a85Var.y);
        Status status = a85.I;
        g(status);
        this.d.R0(status, false);
        for (xe6 xe6Var : (xe6[]) this.f.keySet().toArray(new xe6[0])) {
            m(new w8g(xe6Var, new TaskCompletionSource()));
        }
        i(new wu2(4, null, null));
        if (this.b.q()) {
            a85Var.y.post(new oca(new h39(this, (byte) 25), (byte) 27));
        }
    }

    public final void o() {
        a85 a85Var = this.o;
        ryh.d(a85Var.y);
        q75 q75Var = this.b;
        if (!q75Var.q() && !q75Var.r()) {
            try {
                int O0 = a85Var.h.O0(a85Var.e, q75Var);
                if (O0 != 0) {
                    wu2 wu2Var = new wu2(O0, null, null);
                    String name = q75Var.getClass().getName();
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
                a8g a8gVar = new a8g(a85Var, q75Var, this.c);
                if (q75Var.w()) {
                    m8g m8gVar = this.j;
                    ryh.h(m8gVar);
                    gua guaVar = m8gVar.j;
                    if (guaVar != null) {
                        guaVar.c();
                    }
                    bi4 bi4Var = m8gVar.i;
                    bi4Var.h = Integer.valueOf(System.identityHashCode(m8gVar));
                    sy5 sy5Var = m8gVar.e;
                    Context context = m8gVar.c;
                    yi9 yi9Var = m8gVar.d;
                    m8gVar.j = (gua) sy5Var.a(context, yi9Var.getLooper(), bi4Var, (iua) bi4Var.f, m8gVar, m8gVar);
                    m8gVar.k = a8gVar;
                    Set set = m8gVar.f;
                    if (set != null && !set.isEmpty()) {
                        gua guaVar2 = m8gVar.j;
                        guaVar2.getClass();
                        guaVar2.a(new gi0(guaVar2));
                    } else {
                        yi9Var.post(new oca(m8gVar));
                    }
                }
                try {
                    q75Var.a(a8gVar);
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
        a85 a85Var = this.o;
        if (Looper.myLooper() == a85Var.y.getLooper()) {
            a();
            return;
        }
        a85Var.y.post(new oca(this, (byte) 26));
    }

    @Override
    public final void onConnectionFailed(wu2 wu2Var) {
        l(wu2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        a85 a85Var = this.o;
        if (Looper.myLooper() == a85Var.y.getLooper()) {
            b(i);
            return;
        }
        a85Var.y.post(new fh0(this, i, (byte) 5));
    }
}
