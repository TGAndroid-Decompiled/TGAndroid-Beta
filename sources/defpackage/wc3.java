package defpackage;

import java.util.concurrent.Executor;
public final class wc3 extends v64 implements Executor {
    public static final wc3 c = new ty2();
    public static final ty2 d;

    static {
        xec xecVar = xec.c;
        int i = emb.a;
        if (64 >= i) {
            i = 64;
        }
        d = xecVar.e(m5f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(d44.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
