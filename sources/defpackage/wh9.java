package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class wh9 implements Executor {
    public final ExecutorService a;
    public final ua5 b;

    public wh9(ExecutorService executorService, ua5 ua5Var) {
        this.a = executorService;
        this.b = ua5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
