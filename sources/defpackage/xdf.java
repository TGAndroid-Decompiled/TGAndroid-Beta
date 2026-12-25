package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class xdf extends oqd {
    public final byte b;
    public final TaskCompletionSource c;

    public xdf(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, a26 a26Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                fnf.a(status, a26Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, nc4 nc4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                fnf.a(status, nc4Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, nc4 nc4Var) {
    }

    private final void U(Status status, a26 a26Var) {
    }
}
