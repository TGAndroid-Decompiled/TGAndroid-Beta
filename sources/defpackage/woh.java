package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class woh extends nnh implements RunnableFuture {
    public volatile rae n;

    public woh(Callable callable) {
        this.n = new rae(this, callable);
    }

    @Override
    public final String a() {
        rae raeVar = this.n;
        if (raeVar != null) {
            return qz6.n("task=[", raeVar.toString(), "]");
        }
        return super.a();
    }

    @Override
    public final void d() {
        rae raeVar;
        Object obj = this.a;
        if ((obj instanceof fnh) && ((fnh) obj).a && (raeVar = this.n) != null) {
            px pxVar = rae.h;
            px pxVar2 = rae.f;
            Runnable runnable = (Runnable) raeVar.get();
            if (runnable instanceof Thread) {
                boh bohVar = new boh(raeVar);
                bohVar.setExclusiveOwnerThread(Thread.currentThread());
                if (raeVar.compareAndSet(runnable, bohVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) raeVar.getAndSet(pxVar2)) == pxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) raeVar.getAndSet(pxVar2)) == pxVar) {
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
        rae raeVar = this.n;
        if (raeVar != null) {
            raeVar.run();
        }
        this.n = null;
    }
}
