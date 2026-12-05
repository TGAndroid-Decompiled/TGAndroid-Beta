package defpackage;

import java.util.concurrent.Executor;
public final class zxd implements Executor {
    public static final zxd a;
    public static final zxd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new zxd[]{r0};
    }

    public static zxd[] values() {
        return (zxd[]) b.clone();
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
