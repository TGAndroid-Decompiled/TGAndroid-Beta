package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zed extends bp5 {
    public final TaskCompletionSource b;

    public zed(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        q6f.a(status, null, this.b);
    }
}
