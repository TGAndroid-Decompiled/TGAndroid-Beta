package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class x35 implements eib {
    public final TaskCompletionSource a;

    public x35(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(cc0 cc0Var) {
        int i = cc0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(cc0Var.a);
            return true;
        }
        return false;
    }
}
