package defpackage;

import java.util.concurrent.Executor;
public final class zrh {
    public final Executor a;
    public final Runnable b;

    public zrh(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
