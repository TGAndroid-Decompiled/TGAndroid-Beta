package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class xe6 {
    public final Thread a;
    public final erb b;
    public final ve6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public xe6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, crb crbVar, ve6 ve6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = ve6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper != null && crbVar != null && ve6Var != null) {
            this.b = crbVar.a(looper, new qr3(this, (byte) 1));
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
            this.d.add(new we6(obj));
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
            o7f.p(z);
        }
        ArrayDeque arrayDeque = this.f;
        if (!arrayDeque.isEmpty()) {
            if (this.c != null) {
                erb erbVar = this.b;
                erbVar.getClass();
                Handler handler = erbVar.a;
                if (!handler.hasMessages(1)) {
                    drb a = erbVar.a(1);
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

    public final void c(int i, ue6 ue6Var) {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
        }
        this.f.add(new yc5(new CopyOnWriteArraySet(this.d), i, ue6Var, (byte) 5));
    }

    public final void d() {
        boolean z;
        if (this.i) {
            if (Thread.currentThread() == this.a) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            we6 we6Var = (we6) it.next();
            ve6 ve6Var = this.c;
            we6Var.d = true;
            if (ve6Var != null && we6Var.c) {
                we6Var.c = false;
                ve6Var.e(we6Var.a, we6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, ue6 ue6Var) {
        c(i, ue6Var);
        b();
    }

    public xe6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
