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
public final class yad implements n9d {
    public final Context a;
    public final a9d b;
    public final Looper c;
    public final f9d d;
    public final f9d e;
    public final Map f;
    public final a15 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public ft2 l = null;
    public ft2 m = null;
    public boolean n = false;
    public byte p = 0;

    public yad(Context context, a9d a9dVar, ReentrantLock reentrantLock, Looper looper, g15 g15Var, ps psVar, ps psVar2, f0c f0cVar, rs5 rs5Var, a15 a15Var, ArrayList arrayList, ArrayList arrayList2, ps psVar3, ps psVar4) {
        this.a = context;
        this.b = a9dVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = a15Var;
        this.d = new f9d(context, a9dVar, reentrantLock, looper, g15Var, psVar2, null, psVar4, null, arrayList2, new t29(this, (byte) 23));
        this.e = new f9d(context, a9dVar, reentrantLock, looper, g15Var, psVar, f0cVar, psVar3, rs5Var, arrayList, new us8(this, (byte) 29));
        ?? goaVar = new goa(0);
        Iterator it = ((ns) psVar2.keySet()).iterator();
        while (it.hasNext()) {
            goaVar.put((wn) it.next(), this.d);
        }
        Iterator it2 = ((ns) psVar.keySet()).iterator();
        while (it2.hasNext()) {
            goaVar.put((wn) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(goaVar);
    }

    @Override
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override
    public final boolean b(jbd jbdVar) {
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
                f9d f9dVar = this.e;
                if (!(f9dVar.m instanceof r8d)) {
                    this.i.add(jbdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    f9dVar.a();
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
    public final jg0 c(jg0 jg0Var) {
        PendingIntent activity;
        f9d f9dVar = (f9d) this.f.get(jg0Var.o);
        vye.i(f9dVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (f9dVar != this.e) {
            f9d f9dVar2 = this.d;
            f9dVar2.getClass();
            jg0Var.l();
            return f9dVar2.m.c(jg0Var);
        } else if (i()) {
            a15 a15Var = this.j;
            if (a15Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), a15Var.m(), pad.a | 134217728);
            }
            jg0Var.o(new Status(4, null, activity, null));
            return jg0Var;
        } else {
            f9d f9dVar3 = this.e;
            f9dVar3.getClass();
            jg0Var.l();
            return f9dVar3.m.c(jg0Var);
        }
    }

    @Override
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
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
            this.e.d();
            this.m = new ft2(4, null, null);
            if (z) {
                new jb9(this.c, (byte) 1).post(new pxa(this, (byte) 23));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yad.g():boolean");
    }

    public final void h() {
        Set<jbd> set = this.i;
        for (jbd jbdVar : set) {
            jbdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        ft2 ft2Var = this.m;
        if (ft2Var != null && ft2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        ft2 ft2Var;
        ft2 ft2Var2;
        ft2 ft2Var3 = this.l;
        f9d f9dVar = this.d;
        if (ft2Var3 != null && ft2Var3.c()) {
            ft2 ft2Var4 = this.m;
            if ((ft2Var4 != null && ft2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    a9d a9dVar = this.b;
                    vye.h(a9dVar);
                    a9dVar.g1(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            ft2 ft2Var5 = this.m;
            if (ft2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(ft2Var5);
                f9dVar.d();
                return;
            }
            return;
        }
        ft2 ft2Var6 = this.l;
        f9d f9dVar2 = this.e;
        if (ft2Var6 != null && (ft2Var2 = this.m) != null && ft2Var2.c()) {
            f9dVar2.d();
            ft2 ft2Var7 = this.l;
            vye.h(ft2Var7);
            k(ft2Var7);
            return;
        }
        ft2 ft2Var8 = this.l;
        if (ft2Var8 != null && (ft2Var = this.m) != null) {
            if (f9dVar2.n < f9dVar.n) {
                ft2Var8 = ft2Var;
            }
            k(ft2Var8);
        }
    }

    public final void k(ft2 ft2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.w(ft2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
