package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class zz2 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final uc1 d;
    public final b03 e;

    public zz2(b03 b03Var, long j, Throwable th, Thread thread, uc1 uc1Var) {
        this.e = b03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = uc1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        b03 b03Var = this.e;
        String e = b03Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        b03Var.c.B();
        zea zeaVar = b03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        zeaVar.g(this.b, this.c, "crash", new m64(e, j2, g44.a), true);
        try {
            df4 df4Var = b03Var.g;
            if (!new File((File) df4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        uc1 uc1Var = this.d;
        b03Var.a(false, uc1Var, false);
        b03Var.b(new d61().a, Boolean.FALSE);
        if (!b03Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) uc1Var.h).get()).getTask().onSuccessTask((l13) b03Var.e.b, obj);
    }
}
