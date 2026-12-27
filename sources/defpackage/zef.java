package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zef extends zcf {
    public final byte c;
    public final TaskCompletionSource d;

    public zef(aj4 aj4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, mu7 mu7Var) {
        switch (this.c) {
            case 0:
                t8h.b(status, mu7Var, this.d);
                return;
            default:
                super.T(status, mu7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, ou7 ou7Var) {
        switch (this.c) {
            case 1:
                t8h.b(status, ou7Var, this.d);
                return;
            default:
                super.V(status, ou7Var);
                return;
        }
    }
}
