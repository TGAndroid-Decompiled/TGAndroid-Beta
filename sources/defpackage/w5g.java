package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
public final class w5g implements j4g {
    public final Context a;
    public final w3g b;
    public final Looper c;
    public final b4g d;
    public final b4g e;
    public final Map f;
    public final p75 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public vu2 l = null;
    public vu2 m = null;
    public boolean n = false;
    public byte p = 0;

    public w5g(Context context, w3g w3gVar, ReentrantLock reentrantLock, Looper looper, v75 v75Var, bu buVar, bu buVar2, ai4 ai4Var, ry5 ry5Var, p75 p75Var, ArrayList arrayList, ArrayList arrayList2, bu buVar3, bu buVar4) {
        this.a = context;
        this.b = w3gVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = p75Var;
        this.d = new b4g(context, w3gVar, reentrantLock, looper, v75Var, buVar2, null, buVar4, null, arrayList2, new x6b(this, (byte) 13));
        this.e = new b4g(context, w3gVar, reentrantLock, looper, v75Var, buVar, ai4Var, buVar3, ry5Var, arrayList, new afe(this, (byte) 10));
        ?? wtaVar = new wta(0);
        Iterator it = ((zt) buVar2.keySet()).iterator();
        while (it.hasNext()) {
            wtaVar.put((kp) it.next(), this.d);
        }
        Iterator it2 = ((zt) buVar.keySet()).iterator();
        while (it2.hasNext()) {
            wtaVar.put((kp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(wtaVar);
    }

    @Override
    public final boolean a(h6g h6gVar) {
        boolean z;
        this.o.lock();
        try {
            ReentrantLock reentrantLock = this.o;
            reentrantLock.lock();
            boolean z2 = true;
            if (this.p == 2) {
                z = true;
            } else {
                z = false;
            }
            reentrantLock.unlock();
            if (z || g()) {
                b4g b4gVar = this.e;
                if (!(b4gVar.m instanceof n3g)) {
                    this.i.add(h6gVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    b4gVar.d();
                    return z2;
                }
            }
            z2 = false;
            return z2;
        } finally {
            this.o.unlock();
        }
    }

    @Override
    public final void b() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.b();
        this.e.b();
        h();
    }

    @Override
    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.c(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.c(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override
    public final void d() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.d();
        this.e.d();
    }

    @Override
    public final ji0 e(ji0 ji0Var) {
        PendingIntent activity;
        b4g b4gVar = (b4g) this.f.get(ji0Var.o);
        dvh.i(b4gVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (b4gVar != this.e) {
            b4g b4gVar2 = this.d;
            b4gVar2.getClass();
            ji0Var.l();
            return b4gVar2.m.e(ji0Var);
        } else if (i()) {
            p75 p75Var = this.j;
            if (p75Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), p75Var.m(), l5g.a | 134217728);
            }
            ji0Var.o(new Status(4, null, activity, null));
            return ji0Var;
        } else {
            b4g b4gVar3 = this.e;
            b4gVar3.getClass();
            ji0Var.l();
            return b4gVar3.m.e(ji0Var);
        }
    }

    @Override
    public final void f() {
        boolean z;
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            if (this.p == 2) {
                z = true;
            } else {
                z = false;
            }
            reentrantLock.unlock();
            this.e.b();
            this.m = new vu2(4, null, null);
            if (z) {
                new gh9(this.c, (byte) 1).post(new u5g(this, (byte) 0));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5g.g():boolean");
    }

    public final void h() {
        Set<h6g> set = this.i;
        for (h6g h6gVar : set) {
            h6gVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        vu2 vu2Var = this.m;
        if (vu2Var != null && vu2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        vu2 vu2Var;
        vu2 vu2Var2;
        vu2 vu2Var3 = this.l;
        b4g b4gVar = this.d;
        if (vu2Var3 != null && vu2Var3.d()) {
            vu2 vu2Var4 = this.m;
            if ((vu2Var4 != null && vu2Var4.d()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    w3g w3gVar = this.b;
                    dvh.h(w3gVar);
                    w3gVar.a0(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            vu2 vu2Var5 = this.m;
            if (vu2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(vu2Var5);
                b4gVar.b();
                return;
            }
            return;
        }
        vu2 vu2Var6 = this.l;
        b4g b4gVar2 = this.e;
        if (vu2Var6 != null && (vu2Var2 = this.m) != null && vu2Var2.d()) {
            b4gVar2.b();
            vu2 vu2Var7 = this.l;
            dvh.h(vu2Var7);
            k(vu2Var7);
            return;
        }
        vu2 vu2Var8 = this.l;
        if (vu2Var8 != null && (vu2Var = this.m) != null) {
            if (b4gVar2.n < b4gVar.n) {
                vu2Var8 = vu2Var;
            }
            k(vu2Var8);
        }
    }

    public final void k(vu2 vu2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.h(vu2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
