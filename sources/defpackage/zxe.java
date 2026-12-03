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
    public final void P(Status status, lt5 lt5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                p6f.a(status, lt5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, p74 p74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                p6f.a(status, p74Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, p74 p74Var) {
    }

    private final void U(Status status, lt5 lt5Var) {
    }
}
