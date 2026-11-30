package defpackage;

import java.util.concurrent.Executor;
public final class zb3 extends x54 implements Executor {
    public static final zb3 c = new yx2();
    public static final yx2 d;

    static {
        lcc lccVar = lcc.c;
        int i = sjb.a;
        if (64 >= i) {
            i = 64;
        }
        d = lccVar.e(p2f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(d34.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
