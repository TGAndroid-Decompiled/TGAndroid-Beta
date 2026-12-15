package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
public final class xid implements hf8 {
    public final BasePendingResult a;
    public final TaskCompletionSource b;
    public final if8 c;

    public xid(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, if8 if8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = if8Var;
    }

    @Override
    public final void a(Status status) {
        if (status.b()) {
            BasePendingResult basePendingResult = this.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            j7f.j("Result has already been consumed.", !basePendingResult.j);
            try {
                if (!basePendingResult.d.await(0L, timeUnit)) {
                    basePendingResult.e(Status.n);
                }
            } catch (InterruptedException unused) {
                basePendingResult.e(Status.f);
            }
            j7f.j("Result is not ready.", basePendingResult.g());
            this.b.setResult(this.c.w(basePendingResult.j()));
            return;
        }
        this.b.setException(z1e.a(status));
    }
}
