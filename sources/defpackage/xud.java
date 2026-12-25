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
public final class xud implements ktd {
    public final Context a;
    public final xsd b;
    public final Looper c;
    public final ctd d;
    public final ctd e;
    public final Map f;
    public final vb5 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public tx2 l = null;
    public tx2 m = null;
    public boolean n = false;
    public byte p = 0;

    public xud(Context context, xsd xsdVar, ReentrantLock reentrantLock, Looper looper, ac5 ac5Var, ru ruVar, ru ruVar2, yl4 yl4Var, k46 k46Var, vb5 vb5Var, ArrayList arrayList, ArrayList arrayList2, ru ruVar3, ru ruVar4) {
        this.a = context;
        this.b = xsdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = vb5Var;
        this.d = new ctd(context, xsdVar, reentrantLock, looper, ac5Var, ruVar2, null, ruVar4, null, arrayList2, new ef9(this, (byte) 29));
        this.e = new ctd(context, xsdVar, reentrantLock, looper, ac5Var, ruVar, yl4Var, ruVar3, k46Var, arrayList, new r29(this, (byte) 27));
        ?? f4bVar = new f4b(0);
        Iterator it = ((pu) ruVar2.keySet()).iterator();
        while (it.hasNext()) {
            f4bVar.put((zp) it.next(), this.d);
        }
        Iterator it2 = ((pu) ruVar.keySet()).iterator();
        while (it2.hasNext()) {
            f4bVar.put((zp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(f4bVar);
    }

    @Override
    public final boolean a(jvd jvdVar) {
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
                ctd ctdVar = this.e;
                if (!(ctdVar.m instanceof osd)) {
                    this.i.add(jvdVar);
                    if (this.p == 0) {
                        this.p = (byte) 1;
                    }
                    this.m = null;
                    ctdVar.b();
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
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.b();
        this.e.b();
    }

    @Override
    public final fj0 c(fj0 fj0Var) {
        PendingIntent activity;
        ctd ctdVar = (ctd) this.f.get(fj0Var.o);
        rjf.i(ctdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (ctdVar != this.e) {
            ctd ctdVar2 = this.d;
            ctdVar2.getClass();
            fj0Var.l();
            return ctdVar2.m.c(fj0Var);
        } else if (i()) {
            vb5 vb5Var = this.j;
            if (vb5Var == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(this.a, System.identityHashCode(this.b), vb5Var.m(), mud.a | 134217728);
            }
            fj0Var.o(new Status(4, null, activity, null));
            return fj0Var;
        } else {
            ctd ctdVar3 = this.e;
            ctdVar3.getClass();
            fj0Var.l();
            return ctdVar3.m.c(fj0Var);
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
            this.m = new tx2(4, null, null);
            if (z) {
                new rp9(this.c, (byte) 1).post(new l2b(this, (byte) 26));
            } else {
                h();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xud.g():boolean");
    }

    public final void h() {
        Set<jvd> set = this.i;
        for (jvd jvdVar : set) {
            jvdVar.i.release();
        }
        set.clear();
    }

    public final boolean i() {
        tx2 tx2Var = this.m;
        if (tx2Var != null && tx2Var.b == 4) {
            return true;
        }
        return false;
    }

    public final void j() {
        tx2 tx2Var;
        tx2 tx2Var2;
        tx2 tx2Var3 = this.l;
        ctd ctdVar = this.d;
        if (tx2Var3 != null && tx2Var3.d()) {
            tx2 tx2Var4 = this.m;
            if ((tx2Var4 != null && tx2Var4.d()) || i()) {
                byte b = this.p;
                if (b != 1) {
                    if (b != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = (byte) 0;
                        return;
                    }
                    xsd xsdVar = this.b;
                    rjf.h(xsdVar);
                    xsdVar.O(this.k);
                }
                h();
                this.p = (byte) 0;
                return;
            }
            tx2 tx2Var5 = this.m;
            if (tx2Var5 != null) {
                if (this.p == 1) {
                    h();
                    return;
                }
                k(tx2Var5);
                ctdVar.d();
                return;
            }
            return;
        }
        tx2 tx2Var6 = this.l;
        ctd ctdVar2 = this.e;
        if (tx2Var6 != null && (tx2Var2 = this.m) != null && tx2Var2.d()) {
            ctdVar2.d();
            tx2 tx2Var7 = this.l;
            rjf.h(tx2Var7);
            k(tx2Var7);
            return;
        }
        tx2 tx2Var8 = this.l;
        if (tx2Var8 != null && (tx2Var = this.m) != null) {
            if (ctdVar2.n < ctdVar.n) {
                tx2Var8 = tx2Var;
            }
            k(tx2Var8);
        }
    }

    public final void k(tx2 tx2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.f(tx2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
