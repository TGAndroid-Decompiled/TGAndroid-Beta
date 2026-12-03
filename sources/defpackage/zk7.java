package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class zk7 extends FutureTask {
    public final ay a;

    public zk7(ay ayVar, yk7 yk7Var) {
        super(yk7Var);
        this.a = ayVar;
    }

    @Override
    public final void done() {
        ay ayVar = this.a;
        AtomicBoolean atomicBoolean = ayVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                ayVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                ayVar.b(null);
            }
        } catch (ExecutionException e2) {
            rkc.f("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            rkc.f("An error occurred while executing doInBackground()", th);
        }
    }
}
