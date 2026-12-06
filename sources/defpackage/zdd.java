package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class zdd extends vdd {
    public final TaskCompletionSource h;
    public final vdd n;
    public final kcd r;

    public zdd(kcd kcdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, vdd vddVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = vddVar;
        this.r = kcdVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            kcd kcdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            kcdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new cxa(kcdVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            kcd.b(this.r, this.n);
        }
    }
}
