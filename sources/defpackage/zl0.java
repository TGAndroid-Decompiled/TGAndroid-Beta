package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class zl0 extends c2 {
    public final Thread e;
    public final x74 f;

    public zl0(d03 d03Var, Thread thread, x74 x74Var) {
        super(d03Var, true);
        this.e = thread;
        this.f = x74Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!dy5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
