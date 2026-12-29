package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class w05 implements kab {
    public final TaskCompletionSource a;

    public w05(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(kc0 kc0Var) {
        int i = kc0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(kc0Var.a);
            return true;
        }
        return false;
    }
}
