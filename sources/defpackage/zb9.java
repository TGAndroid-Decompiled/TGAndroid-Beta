package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
public final class zb9 implements Executor {
    public final ExecutorService a;
    public final kr5 b;

    public zb9(ExecutorService executorService, kr5 kr5Var) {
        this.a = executorService;
        this.b = kr5Var;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
