package defpackage;

import java.util.concurrent.Executor;
public final class w0e implements Executor {
    public static final w0e a;
    public static final w0e[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new w0e[]{r0};
    }

    public static w0e[] values() {
        return (w0e[]) b.clone();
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
