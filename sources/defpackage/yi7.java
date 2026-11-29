package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class yi7 extends FutureTask {
    public final oy a;

    public yi7(oy oyVar, xi7 xi7Var) {
        super(xi7Var);
        this.a = oyVar;
    }

    @Override
    public final void done() {
        oy oyVar = this.a;
        AtomicBoolean atomicBoolean = oyVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                oyVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                oyVar.b(null);
            }
        } catch (ExecutionException e2) {
            okb.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            okb.h("An error occurred while executing doInBackground()", th);
        }
    }
}
