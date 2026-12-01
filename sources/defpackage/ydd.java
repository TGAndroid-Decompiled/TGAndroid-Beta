package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ydd extends ho5 {
    public final TaskCompletionSource b;

    public ydd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        q5f.a(status, null, this.b);
    }
}
