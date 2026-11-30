package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class wcd extends jn5 {
    public final TaskCompletionSource b;

    public wcd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        n4f.a(status, null, this.b);
    }
}
