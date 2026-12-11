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
public final class zgd implements ofd {
    public final Context a;
    public final bfd b;
    public final Looper c;
    public final gfd d;
    public final gfd e;
    public final Map f;
    public final h55 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public av2 l = null;
    public av2 m = null;
    public boolean n = false;
    public byte p = 0;

    public zgd(Context context, bfd bfdVar, ReentrantLock reentrantLock, Looper looper, m55 m55Var, ot otVar, ot otVar2, qg4 qg4Var, cx5 cx5Var, h55 h55Var, ArrayList arrayList, ArrayList arrayList2, ot otVar3, ot otVar4) {
        this.a = context;
        this.b = bfdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = h55Var;
        this.d = new gfd(context, bfdVar, reentrantLock, looper, m55Var, otVar2, null, otVar4, null, arrayList2, new fu8(this, (byte) 28));
        this.e = new gfd(context, bfdVar, reentrantLock, looper, m55Var, otVar, qg4Var, otVar3, cx5Var, arrayList, new uj9(this, (byte) 22));
        ?? auaVar = new aua(0);
        Iterator it = ((mt) otVar2.keySet()).iterator();
        while (it.hasNext()) {
            auaVar.put((xo) it.next(), this.d);
        }
        Iterator it2 = ((mt) otVar.keySet()).iterator();
        while (it2.hasNext()) {
            auaVar.put((xo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(auaVar);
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
    public final boolean b(khd khdVar) {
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
                gfd gfdVar = this.e;
                if (!(gfdVar.m instanceof sed)) {
                    this.i.add(khdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    gfdVar.a();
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
    public final th0 c(th0 th0Var) {
        PendingIntent activity;
        gfd gfdVar = (gfd) this.f.get(th0Var.o);
        f5f.i(gfdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (gfdVar != this.e) {
            gfd gfdVar2 = this.d;
            gfdVar2.getClass();
            th0Var.l();
            return gfdVar2.m.c(th0Var);
        } else if (i()) {
            h55 h55Var = this.j;
            if (h55Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), h55Var.m(), qgd.a | 134217728);
            }
            th0Var.o(new Status(4, null, activity, null));
            return th0Var;
        } else {
            gfd gfdVar3 = this.e;
            gfdVar3.getClass();
            th0Var.l();
            return gfdVar3.m.c(th0Var);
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
            this.m = new av2(4, null, null);
            if (z) {
                new vg9(this.c, (byte) 1).post(new osa(this, (byte) 24));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgd.g():boolean");
    }

    public final void h() {
        Set<khd> set = this.i;
        for (khd khdVar : set) {
            khdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        av2 av2Var = this.m;
        if (av2Var != null && av2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        av2 av2Var;
        av2 av2Var2;
        av2 av2Var3 = this.l;
        gfd gfdVar = this.d;
        if (av2Var3 != null && av2Var3.c()) {
            av2 av2Var4 = this.m;
            if ((av2Var4 != null && av2Var4.c()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    bfd bfdVar = this.b;
                    f5f.h(bfdVar);
                    bfdVar.e1(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            av2 av2Var5 = this.m;
            if (av2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(av2Var5);
                gfdVar.d();
                return;
            }
            return;
        }
        av2 av2Var6 = this.l;
        gfd gfdVar2 = this.e;
        if (av2Var6 != null && (av2Var2 = this.m) != null && av2Var2.c()) {
            gfdVar2.d();
            av2 av2Var7 = this.l;
            f5f.h(av2Var7);
            k(av2Var7);
            return;
        }
        av2 av2Var8 = this.l;
        if (av2Var8 != null && (av2Var = this.m) != null) {
            if (gfdVar2.n < gfdVar.n) {
                av2Var8 = av2Var;
            }
            k(av2Var8);
        }
    }

    public final void k(av2 av2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.v(av2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
