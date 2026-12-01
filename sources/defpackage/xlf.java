package defpackage;

import java.util.concurrent.Executor;
public final class xlf {
    public static final xlf d = new xlf();
    public final Runnable a;
    public final Executor b;
    public xlf c;

    public xlf() {
        this.a = null;
        this.b = null;
    }

    public xlf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
