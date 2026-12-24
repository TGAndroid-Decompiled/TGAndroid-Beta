package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class ytd implements bj0 {
    public final WeakReference a;
    public final bq b;
    public final boolean c;

    public ytd(dud dudVar, bq bqVar, boolean z) {
        this.a = new WeakReference(dudVar);
        this.b = bqVar;
        this.c = z;
    }

    @Override
    public final void a(vx2 vx2Var) {
        boolean z;
        dud dudVar = (dud) this.a.get();
        if (dudVar == null) {
            return;
        }
        ReentrantLock reentrantLock = dudVar.b;
        if (Looper.myLooper() == dudVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        zkf.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (dudVar.j(0)) {
                if (!vx2Var.d()) {
                    dudVar.f(vx2Var, this.b, this.c);
                }
                if (dudVar.k()) {
                    dudVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
