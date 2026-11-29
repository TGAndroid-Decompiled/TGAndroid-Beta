package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class w8d extends s8d {
    public final TaskCompletionSource h;
    public final s8d n;
    public final h7d r;

    public w8d(h7d h7dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, s8d s8dVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = s8dVar;
        this.r = h7dVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            h7d h7dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            h7dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new ufb(h7dVar, taskCompletionSource, false, (byte) 8));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            h7d.b(this.r, this.n);
        }
    }
}
