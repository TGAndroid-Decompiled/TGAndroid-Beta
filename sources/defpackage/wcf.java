package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class wcf extends scf {
    public final TaskCompletionSource h;
    public final scf n;
    public final hbf r;

    public wcf(hbf hbfVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, scf scfVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = scfVar;
        this.r = hbfVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            hbf hbfVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            hbfVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new x5b(hbfVar, taskCompletionSource, (byte) 10));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            hbf.b(this.r, this.n);
        }
    }
}
