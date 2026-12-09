package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class yl0 extends c2 {
    public final Thread e;
    public final i74 f;

    public yl0(tz2 tz2Var, Thread thread, i74 i74Var) {
        super(tz2Var, true);
        this.e = thread;
        this.f = i74Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!hx5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
