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
public final class zcd implements hdd, t35 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final s35 d;
    public final scd e;
    public final bt f;
    public final HashMap i = new HashMap();
    public final yf4 j;
    public final bt k;
    public final lv5 l;
    public volatile xcd m;
    public int n;
    public final ucd o;
    public final gdd p;

    public zcd(Context context, ucd ucdVar, ReentrantLock reentrantLock, Looper looper, s35 s35Var, bt btVar, yf4 yf4Var, bt btVar2, lv5 lv5Var, ArrayList arrayList, gdd gddVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = s35Var;
        this.f = btVar;
        this.j = yf4Var;
        this.k = btVar2;
        this.l = lv5Var;
        this.o = ucdVar;
        this.p = gddVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ped) arrayList.get(i)).c = this;
        }
        this.e = new scd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new u59(this, (byte) 21);
    }

    @Override
    public final void a() {
        this.m.a();
    }

    @Override
    public final boolean b(efd efdVar) {
        return false;
    }

    @Override
    public final hh0 c(hh0 hh0Var) {
        hh0Var.l();
        return this.m.c(hh0Var);
    }

    @Override
    public final void d() {
        if (this.m.m1()) {
            this.i.clear();
        }
    }

    @Override
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((zs) this.k.keySet()).iterator();
        while (it.hasNext()) {
            mo moVar = (mo) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) moVar.c).println(":");
            m35 m35Var = (m35) this.f.get(moVar.b);
            u2f.h(m35Var);
            m35Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof lcd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new u59(this, (byte) 21);
            this.m.H1();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.J(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.F0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override
    public final void f() {
    }
}
