package defpackage;

import java.util.concurrent.Executor;
public final class yd4 implements Executor {
    public final byte a;
    public final h1c b;

    public yd4(h1c h1cVar, byte b) {
        this.a = b;
        this.b = h1cVar;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
