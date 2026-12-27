package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class w45 implements vjb {
    public final TaskCompletionSource a;

    public w45(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(ad0 ad0Var) {
        int i = ad0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(ad0Var.a);
            return true;
        }
        return false;
    }
}
