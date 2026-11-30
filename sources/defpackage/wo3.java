package defpackage;

import java.util.concurrent.Executor;
public final class wo3 implements Executor {
    public static final wo3 a;
    public static final wo3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new wo3[]{r0};
    }

    public static wo3 valueOf(String str) {
        return (wo3) Enum.valueOf(wo3.class, str);
    }

    public static wo3[] values() {
        return (wo3[]) b.clone();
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
