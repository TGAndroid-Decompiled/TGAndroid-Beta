package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class wr7 {
    public final WeakReference a;
    public final Executor b;
    public final oy2 c;

    public wr7(oy2 oy2Var, fd3 fd3Var, Executor executor) {
        this.c = oy2Var;
        this.a = new WeakReference(fd3Var);
        this.b = executor;
    }
}
