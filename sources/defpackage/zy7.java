package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
public final class zy7 {
    public final WeakReference a;
    public final Executor b;
    public final u03 c;

    public zy7(u03 u03Var, vf3 vf3Var, Executor executor) {
        this.c = u03Var;
        this.a = new WeakReference(vf3Var);
        this.b = executor;
    }
}
