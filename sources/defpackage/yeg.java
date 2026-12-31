package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class yeg implements zh0 {
    public final WeakReference a;
    public final op b;
    public final boolean c;

    public yeg(dfg dfgVar, op opVar, boolean z) {
        this.a = new WeakReference(dfgVar);
        this.b = opVar;
        this.c = z;
    }

    @Override
    public final void a(gt2 gt2Var) {
        boolean z;
        dfg dfgVar = (dfg) this.a.get();
        if (dfgVar == null) {
            return;
        }
        ReentrantLock reentrantLock = dfgVar.b;
        if (Looper.myLooper() == dfgVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        z6i.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (dfgVar.i(0)) {
                if (!gt2Var.d()) {
                    dfgVar.c(gt2Var, this.b, this.c);
                }
                if (dfgVar.j()) {
                    dfgVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
