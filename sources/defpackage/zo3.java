package defpackage;

import java.util.concurrent.Executor;
public final class zo3 implements Executor {
    public static final zo3 a;
    public static final zo3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new zo3[]{r0};
    }

    public static zo3 valueOf(String str) {
        return (zo3) Enum.valueOf(zo3.class, str);
    }

    public static zo3[] values() {
        return (zo3[]) b.clone();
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
