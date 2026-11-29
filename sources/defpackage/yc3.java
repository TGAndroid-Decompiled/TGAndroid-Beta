package defpackage;

import java.util.concurrent.Executor;
public final class yc3 extends s64 implements Executor {
    public static final yc3 c = new vy2();
    public static final vy2 d;

    static {
        wcc wccVar = wcc.c;
        int i = ckb.a;
        if (64 >= i) {
            i = 64;
        }
        d = wccVar.e(b3f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(z34.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
