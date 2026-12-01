package defpackage;

import java.util.concurrent.Executor;
public final class wc3 extends u64 implements Executor {
    public static final wc3 c = new ty2();
    public static final ty2 d;

    static {
        zec zecVar = zec.c;
        int i = fmb.a;
        if (64 >= i) {
            i = 64;
        }
        d = zecVar.e(n5f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(c44.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
