package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class wy4 implements x8b {
    public final klc a;
    public final TaskCompletionSource b;

    public wy4(klc klcVar, TaskCompletionSource taskCompletionSource) {
        this.a = klcVar;
        this.b = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override
    public final boolean b(qb0 qb0Var) {
        if (qb0Var.b == 4 && !this.a.a(qb0Var)) {
            String str = qb0Var.c;
            if (str != null) {
                this.b.setResult(new hb0(qb0Var.e, qb0Var.f, str));
                return true;
            }
            c9d.i("Null token");
        }
        return false;
    }
}
