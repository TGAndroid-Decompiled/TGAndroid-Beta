package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class xx4 implements m3b {
    public final ckf a;
    public final TaskCompletionSource b;

    public xx4(ckf ckfVar, TaskCompletionSource taskCompletionSource) {
        this.a = ckfVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(fc0 fc0Var) {
        if (fc0Var.b == 4 && !this.a.a(fc0Var)) {
            String str = fc0Var.c;
            if (str != null) {
                this.b.setResult(new wb0(fc0Var.e, fc0Var.f, str));
                return true;
            }
            scg.i("Null token");
        }
        return false;
    }
}
