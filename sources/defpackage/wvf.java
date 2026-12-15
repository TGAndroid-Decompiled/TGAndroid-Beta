package defpackage;

import java.util.concurrent.Executor;
public final class wvf {
    public final Executor a;
    public final Runnable b;

    public wvf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
