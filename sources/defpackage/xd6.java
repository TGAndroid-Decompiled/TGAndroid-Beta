package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class xd6 {
    public final Thread a;
    public final kpb b;
    public final vd6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public xd6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, ipb ipbVar, vd6 vd6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = vd6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && ipbVar != null && vd6Var != null) {
            this.b = ipbVar.a(looper, new ar3(this, (byte) 1));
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
            this.d.add(new wd6(obj));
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
            p5f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                kpb kpbVar = this.b;
                kpbVar.getClass();
                Handler handler = kpbVar.a;
                if (!handler.hasMessages(1)) {
                    jpb a = kpbVar.a(1);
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

    public final void c(int i, ud6 ud6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
        }
        this.f.add(new yb5(new CopyOnWriteArraySet(this.d), i, ud6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            wd6 wd6Var = (wd6) it.next();
            vd6 vd6Var = this.c;
            wd6Var.d = true;
            if (vd6Var != null && wd6Var.c) {
                wd6Var.c = false;
                vd6Var.f(wd6Var.a, wd6Var.b.g());
            }
        }
        this.d.clear();
    }

    public final void e(int i, ud6 ud6Var) {
        c(i, ud6Var);
        b();
    }

    public xd6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
