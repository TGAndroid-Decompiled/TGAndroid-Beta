package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class yid extends nr5 {
    public final TaskCompletionSource b;

    public yid(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        taf.a(status, null, this.b);
    }
}
