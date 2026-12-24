package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class yl0 extends c2 {
    public final Thread e;
    public final v74 f;

    public yl0(a03 a03Var, Thread thread, v74 v74Var) {
        super(a03Var, true);
        this.e = thread;
        this.f = v74Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!ry5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
