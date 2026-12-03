package defpackage;

import java.util.concurrent.Executor;
public final class vud {
    public static final vud d = new vud();
    public final Runnable a;
    public final Executor b;
    public vud c;

    public vud() {
        this.a = null;
        this.b = null;
    }

    public vud(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
