package defpackage;

import java.util.concurrent.Executor;
public final class wlf {
    public static final wlf d = new wlf();
    public final Runnable a;
    public final Executor b;
    public wlf c;

    public wlf() {
        this.a = null;
        this.b = null;
    }

    public wlf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
