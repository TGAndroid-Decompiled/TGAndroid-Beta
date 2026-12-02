package defpackage;

import java.util.concurrent.Executor;
public final class xmf {
    public static final xmf d = new xmf();
    public final Runnable a;
    public final Executor b;
    public xmf c;

    public xmf() {
        this.a = null;
        this.b = null;
    }

    public xmf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
