package defpackage;

import java.util.concurrent.Executor;
public final class xyd implements Executor {
    public static final xyd a;
    public static final xyd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new xyd[]{r0};
    }

    public static xyd[] values() {
        return (xyd[]) b.clone();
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
