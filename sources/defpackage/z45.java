package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class z45 implements djb {
    public final TaskCompletionSource a;

    public z45(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(cd0 cd0Var) {
        int i = cd0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(cd0Var.a);
            return true;
        }
        return false;
    }
}
