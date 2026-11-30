package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
public final class y8c extends do4 implements RunnableFuture {
    public volatile x8c n;

    public y8c(Callable callable) {
        this.n = new x8c(this, callable);
    }

    @Override
    public final void d() {
        x8c x8cVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (x8cVar = this.n) != null) {
            sv svVar = x8c.e;
            sv svVar2 = x8c.d;
            Runnable runnable = (Runnable) x8cVar.get();
            if (runnable instanceof Thread) {
                ts5 ts5Var = new ts5(x8cVar);
                ts5Var.a(Thread.currentThread());
                if (x8cVar.compareAndSet(runnable, ts5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) x8cVar.getAndSet(svVar2)) == svVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override
    public final String j() {
        x8c x8cVar = this.n;
        if (x8cVar != null) {
            return "task=[" + x8cVar + "]";
        }
        return super.j();
    }

    @Override
    public final void run() {
        x8c x8cVar = this.n;
        if (x8cVar != null) {
            x8cVar.run();
        }
        this.n = null;
    }
}
