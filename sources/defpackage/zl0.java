package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class zl0 extends c2 {
    public final Thread e;
    public final y74 f;

    public zl0(d03 d03Var, Thread thread, y74 y74Var) {
        super(d03Var, true);
        this.e = thread;
        this.f = y74Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!gy5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
