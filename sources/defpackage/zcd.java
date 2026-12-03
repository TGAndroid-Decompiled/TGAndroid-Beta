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
public final class zcd implements hdd, v35 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final u35 d;
    public final scd e;
    public final ct f;
    public final HashMap i = new HashMap();
    public final ag4 j;
    public final ct k;
    public final nv5 l;
    public volatile xcd m;
    public int n;
    public final ucd o;
    public final gdd p;

    public zcd(Context context, ucd ucdVar, ReentrantLock reentrantLock, Looper looper, u35 u35Var, ct ctVar, ag4 ag4Var, ct ctVar2, nv5 nv5Var, ArrayList arrayList, gdd gddVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = u35Var;
        this.f = ctVar;
        this.j = ag4Var;
        this.k = ctVar2;
        this.l = nv5Var;
        this.o = ucdVar;
        this.p = gddVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ped) arrayList.get(i)).c = this;
        }
        this.e = new scd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new v59(this, (byte) 21);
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
    public final ih0 c(ih0 ih0Var) {
        ih0Var.l();
        return this.m.c(ih0Var);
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
        Iterator it = ((at) this.k.keySet()).iterator();
        while (it.hasNext()) {
            no noVar = (no) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) noVar.c).println(":");
            o35 o35Var = (o35) this.f.get(noVar.b);
            u2f.h(o35Var);
            o35Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final boolean g() {
        return this.m instanceof lcd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new v59(this, (byte) 21);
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
