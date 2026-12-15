package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
public final class ygd implements ghd, d65 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final c65 d;
    public final rgd e;
    public final pt f;
    public final HashMap i = new HashMap();
    public final eh4 j;
    public final pt k;
    public final yx5 l;
    public volatile wgd m;
    public int n;
    public final tgd o;
    public final fhd p;

    public ygd(Context context, tgd tgdVar, ReentrantLock reentrantLock, Looper looper, c65 c65Var, pt ptVar, eh4 eh4Var, pt ptVar2, yx5 yx5Var, ArrayList arrayList, fhd fhdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = c65Var;
        this.f = ptVar;
        this.j = eh4Var;
        this.k = ptVar2;
        this.l = yx5Var;
        this.o = tgdVar;
        this.p = fhdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((pid) arrayList.get(i)).c = this;
        }
        this.e = new rgd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new fv8(this, (byte) 28);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(ejd ejdVar) {
        return false;
    }

    @Override
    public final void c() {
        if (this.m.c1()) {
            this.i.clear();
        }
    }

    @Override
    public final void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((nt) this.k.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) apVar.c).println(":");
            w55 w55Var = (w55) this.f.get(apVar.b);
            z6f.h(w55Var);
            w55Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean f() {
        return this.m instanceof kgd;
    }

    @Override
    public final th0 g(th0 th0Var) {
        th0Var.l();
        return this.m.g(th0Var);
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new fv8(this, (byte) 28);
            this.m.x1();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.O(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.J0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void e() {
    }
}
