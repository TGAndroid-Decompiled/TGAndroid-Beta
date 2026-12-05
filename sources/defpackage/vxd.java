package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class vxd extends yze {
    public final TaskCompletionSource b;
    public final dzd c;

    public vxd(TaskCompletionSource taskCompletionSource, dzd dzdVar) {
        this.b = taskCompletionSource;
        this.c = dzdVar;
    }

    @Override
    public final void t(uie uieVar) {
        i8f.a(uieVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
