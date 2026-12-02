package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class zk7 extends FutureTask {
    public final zx a;

    public zk7(zx zxVar, yk7 yk7Var) {
        super(yk7Var);
        this.a = zxVar;
    }

    @Override
    public final void done() {
        zx zxVar = this.a;
        AtomicBoolean atomicBoolean = zxVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                zxVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                zxVar.b(null);
            }
        } catch (ExecutionException e2) {
            rkc.f("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            rkc.f("An error occurred while executing doInBackground()", th);
        }
    }
}
