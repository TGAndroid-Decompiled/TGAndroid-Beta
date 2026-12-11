package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class z03 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final rd1 d;
    public final b13 e;

    public z03(b13 b13Var, long j, Throwable th, Thread thread, rd1 rd1Var) {
        this.e = b13Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = rd1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        b13 b13Var = this.e;
        String e = b13Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        b13Var.c.r();
        xha xhaVar = b13Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        xhaVar.g(this.b, this.c, "crash", new o74(e, j2, i54.a), true);
        try {
            qg4 qg4Var = b13Var.g;
            if (!new File((File) qg4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        rd1 rd1Var = this.d;
        b13Var.a(false, rd1Var, false);
        b13Var.b(new a71().a, Boolean.FALSE);
        if (!b13Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).getTask().onSuccessTask((m23) b13Var.e.b, obj);
    }
}
