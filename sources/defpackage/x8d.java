package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class x8d extends d7d {
    public final TaskCompletionSource b;

    public x8d(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
    }
}
