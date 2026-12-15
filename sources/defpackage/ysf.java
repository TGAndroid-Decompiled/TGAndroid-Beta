package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class ysf extends prf implements RunnableFuture {
    public volatile sgc n;

    public ysf(Callable callable) {
        this.n = new sgc(this, callable);
    }

    @Override
    public final String a() {
        sgc sgcVar = this.n;
        if (sgcVar != null) {
            return jo4.x("task=[", sgcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        sgc sgcVar;
        Object obj = this.a;
        if ((obj instanceof hrf) && ((hrf) obj).a && (sgcVar = this.n) != null) {
            pw pwVar = sgc.h;
            pw pwVar2 = sgc.f;
            Runnable runnable = (Runnable) sgcVar.get();
            if (runnable instanceof Thread) {
                dsf dsfVar = new dsf(sgcVar);
                dsfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (sgcVar.compareAndSet(runnable, dsfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) sgcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) sgcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.n = null;
    }

    @Override
    public final void run() {
        sgc sgcVar = this.n;
        if (sgcVar != null) {
            sgcVar.run();
        }
        this.n = null;
    }
}
