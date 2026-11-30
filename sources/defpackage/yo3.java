package defpackage;

import java.util.concurrent.Executor;
public final class yo3 implements Executor {
    public static final yo3 a;
    public static final yo3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new yo3[]{r0};
    }

    public static yo3 valueOf(String str) {
        return (yo3) Enum.valueOf(yo3.class, str);
    }

    public static yo3[] values() {
        return (yo3[]) b.clone();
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
