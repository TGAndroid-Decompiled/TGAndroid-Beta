package defpackage;

import java.util.concurrent.Executor;
public final class wtd {
    public static final wtd d = new wtd();
    public final Runnable a;
    public final Executor b;
    public wtd c;

    public wtd() {
        this.a = null;
        this.b = null;
    }

    public wtd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
