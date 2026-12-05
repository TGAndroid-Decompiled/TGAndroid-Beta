package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class wfd extends wdd {
    public final byte c;
    public final TaskCompletionSource d;

    public wfd(sd4 sd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, ll7 ll7Var) {
        switch (this.c) {
            case 0:
                i8f.b(status, ll7Var, this.d);
                return;
            default:
                super.T(status, ll7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, nl7 nl7Var) {
        switch (this.c) {
            case 1:
                i8f.b(status, nl7Var, this.d);
                return;
            default:
                super.V(status, nl7Var);
                return;
        }
    }
}
