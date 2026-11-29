package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zad extends z8d {
    public final byte c;
    public final TaskCompletionSource d;

    public zad(tb4 tb4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, zi7 zi7Var) {
        switch (this.c) {
            case 0:
                g3f.b(status, zi7Var, this.d);
                return;
            default:
                super.T(status, zi7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, bj7 bj7Var) {
        switch (this.c) {
            case 1:
                g3f.b(status, bj7Var, this.d);
                return;
            default:
                super.V(status, bj7Var);
                return;
        }
    }
}
