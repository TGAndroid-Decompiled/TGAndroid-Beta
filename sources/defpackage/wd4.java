package defpackage;

import java.util.concurrent.Executor;
public final class wd4 implements Executor {
    public final byte a;
    public final a0c b;

    public wd4(a0c a0cVar, byte b) {
        this.a = b;
        this.b = a0cVar;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
