package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class ze6 {
    public final apb a;
    public final Thread b;
    public final cpb c;
    public final xe6 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public ze6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, apb apbVar, xe6 xe6Var, boolean z) {
        this.a = apbVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = xe6Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper != null && apbVar != null && xe6Var != null) {
            this.c = apbVar.a(looper, new fs3(this, (byte) 1));
        } else {
            this.c = null;
        }
        this.j = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.h) {
            if (this.i) {
                return;
            }
            this.e.add(new ye6(obj));
        }
    }

    public final void b() {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
        }
        ArrayDeque arrayDeque = this.g;
        if (!arrayDeque.isEmpty()) {
            if (this.d != null) {
                cpb cpbVar = this.c;
                cpbVar.getClass();
                Handler handler = cpbVar.a;
                if (!handler.hasMessages(1)) {
                    bpb a = cpbVar.a(1);
                    Message message = a.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    a.a();
                }
            }
            ArrayDeque arrayDeque2 = this.f;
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

    public final void c(int i, we6 we6Var) {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
        }
        this.g.add(new lb5(new CopyOnWriteArraySet(this.e), i, we6Var, (byte) 6));
    }

    public final void d() {
        boolean z;
        if (this.j) {
            if (Thread.currentThread() == this.b) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ye6 ye6Var = (ye6) it.next();
            xe6 xe6Var = this.d;
            ye6Var.d = true;
            if (xe6Var != null && ye6Var.c) {
                ye6Var.c = false;
                xe6Var.h(ye6Var.a, ye6Var.b.h());
            }
        }
        this.e.clear();
    }

    public final void e(int i, we6 we6Var) {
        c(i, we6Var);
        b();
    }

    public ze6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public ze6(Looper looper) {
        this(looper.getThread());
    }
}
