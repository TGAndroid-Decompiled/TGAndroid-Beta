package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zve extends j8d {
    public final byte b;
    public final TaskCompletionSource c;

    public zve(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, tr5 tr5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                n4f.a(status, tr5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, y54 y54Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                n4f.a(status, y54Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, y54 y54Var) {
    }

    private final void U(Status status, tr5 tr5Var) {
    }
}
