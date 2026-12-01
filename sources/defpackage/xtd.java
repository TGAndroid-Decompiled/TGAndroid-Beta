package defpackage;

import java.util.concurrent.Executor;
public final class xtd {
    public static final xtd d = new xtd();
    public final Runnable a;
    public final Executor b;
    public xtd c;

    public xtd() {
        this.a = null;
        this.b = null;
    }

    public xtd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
