package defpackage;

import java.util.concurrent.Executor;
public final class wud {
    public static final wud d = new wud();
    public final Runnable a;
    public final Executor b;
    public wud c;

    public wud() {
        this.a = null;
        this.b = null;
    }

    public wud(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
