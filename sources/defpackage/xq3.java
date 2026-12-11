package defpackage;

import java.util.concurrent.Executor;
public final class xq3 implements Executor {
    public static final xq3 a;
    public static final xq3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new xq3[]{r0};
    }

    public static xq3 valueOf(String str) {
        return (xq3) Enum.valueOf(xq3.class, str);
    }

    public static xq3[] values() {
        return (xq3[]) b.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public final String toString() {
        return "DirectExecutor";
    }
}
