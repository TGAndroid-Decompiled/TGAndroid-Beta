package defpackage;

import java.util.concurrent.Executor;
public final class wmf {
    public static final wmf d = new wmf();
    public final Runnable a;
    public final Executor b;
    public wmf c;

    public wmf() {
        this.a = null;
        this.b = null;
    }

    public wmf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
