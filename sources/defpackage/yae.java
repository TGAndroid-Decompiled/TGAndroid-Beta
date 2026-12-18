package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class yae extends bdf {
    public final TaskCompletionSource b;
    public final fce c;

    public yae(TaskCompletionSource taskCompletionSource, fce fceVar) {
        this.b = taskCompletionSource;
        this.c = fceVar;
    }

    @Override
    public final void t(yve yveVar) {
        amf.a(yveVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
