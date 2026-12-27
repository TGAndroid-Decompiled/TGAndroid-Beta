package defpackage;

import java.util.concurrent.Executor;
public final class zwf implements Executor {
    public static final zwf a;
    public static final zwf[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new zwf[]{r0};
    }

    public static zwf[] values() {
        return (zwf[]) b.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
