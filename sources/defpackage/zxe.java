package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zxe extends lad {
    public final byte b;
    public final TaskCompletionSource c;

    public zxe(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, jt5 jt5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                p6f.a(status, jt5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, o74 o74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                p6f.a(status, o74Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, o74 o74Var) {
    }

    private final void U(Status status, jt5 jt5Var) {
    }
}
