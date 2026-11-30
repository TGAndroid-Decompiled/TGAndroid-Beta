package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class x9d extends mmb {
    public final lmb d;

    public x9d(lmb lmbVar, j94[] j94VarArr, boolean z, int i) {
        super(j94VarArr, z, i);
        this.d = lmbVar;
    }

    @Override
    public final void c(a15 a15Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(a15Var, taskCompletionSource);
    }
}
