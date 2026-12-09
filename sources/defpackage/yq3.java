package defpackage;

import java.util.concurrent.Executor;
public final class yq3 implements Executor {
    public static final yq3 a;
    public static final yq3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new yq3[]{r0};
    }

    public static yq3 valueOf(String str) {
        return (yq3) Enum.valueOf(yq3.class, str);
    }

    public static yq3[] values() {
        return (yq3[]) b.clone();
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
