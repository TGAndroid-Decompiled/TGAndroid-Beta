package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class wsf extends nrf implements RunnableFuture {
    public volatile qgc n;

    public wsf(Callable callable) {
        this.n = new qgc(this, callable);
    }

    @Override
    public final String a() {
        qgc qgcVar = this.n;
        if (qgcVar != null) {
            return jo4.x("task=[", qgcVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        qgc qgcVar;
        Object obj = this.a;
        if ((obj instanceof frf) && ((frf) obj).a && (qgcVar = this.n) != null) {
            pw pwVar = qgc.h;
            pw pwVar2 = qgc.f;
            Runnable runnable = (Runnable) qgcVar.get();
            if (runnable instanceof Thread) {
                bsf bsfVar = new bsf(qgcVar);
                bsfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (qgcVar.compareAndSet(runnable, bsfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) qgcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) qgcVar.getAndSet(pwVar2)) == pwVar) {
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
        qgc qgcVar = this.n;
        if (qgcVar != null) {
            qgcVar.run();
        }
        this.n = null;
    }
}
