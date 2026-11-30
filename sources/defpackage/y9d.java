package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class y9d implements Runnable {
    private final TaskCompletionSource a;

    public y9d() {
        this.a = null;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public abstract void b();

    public final TaskCompletionSource c() {
        return this.a;
    }

    @Override
    public final void run() {
        try {
            b();
        } catch (Exception e) {
            a(e);
        }
    }

    public y9d(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }
}
