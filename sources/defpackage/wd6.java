package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class wd6 {
    public final Thread a;
    public final gpb b;
    public final ud6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public wd6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, epb epbVar, ud6 ud6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = ud6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && epbVar != null && ud6Var != null) {
            this.b = epbVar.a(looper, new zq3(this, (byte) 1));
        } else {
            this.b = null;
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new vd6(obj));
        }
    }

    public final void b() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                gpb gpbVar = this.b;
                gpbVar.getClass();
                Handler handler = gpbVar.a;
                if (!handler.hasMessages(1)) {
                    fpb a = gpbVar.a(1);
                    Message message = a.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    a.a();
                }
            }
            ArrayDeque arrayDeque2 = this.e;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque2.addAll(arrayDeque);
            arrayDeque.clear();
            if (isEmpty) {
                while (!arrayDeque2.isEmpty()) {
                    ((Runnable) arrayDeque2.peekFirst()).run();
                    arrayDeque2.removeFirst();
                }
            }
        }
    }

    public final void c(int i, td6 td6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
        }
        this.f.add(new yb5(new CopyOnWriteArraySet(this.d), i, td6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            vd6 vd6Var = (vd6) it.next();
            ud6 ud6Var = this.c;
            vd6Var.d = true;
            if (ud6Var != null && vd6Var.c) {
                vd6Var.c = false;
                ud6Var.f(vd6Var.a, vd6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, td6 td6Var) {
        c(i, td6Var);
        b();
    }

    public wd6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
