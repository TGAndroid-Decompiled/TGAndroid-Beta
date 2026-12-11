package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class zl0 extends c2 {
    public final Thread e;
    public final h74 f;

    public zl0(qz2 qz2Var, Thread thread, h74 h74Var) {
        super(qz2Var, true);
        this.e = thread;
        this.f = h74Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!fx5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
