package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class yed extends ap5 {
    public final TaskCompletionSource b;

    public yed(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        p6f.a(status, null, this.b);
    }
}
