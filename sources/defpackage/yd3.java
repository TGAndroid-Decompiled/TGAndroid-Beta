package defpackage;

import java.util.concurrent.Executor;
public final class yd3 extends w74 implements Executor {
    public static final yd3 c = new tz2();
    public static final tz2 d;

    static {
        aic aicVar = aic.c;
        int i = lpb.a;
        if (64 >= i) {
            i = 64;
        }
        d = aicVar.e(v8f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(e54.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
