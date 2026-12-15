package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class ygd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public ygd(dhd dhdVar, ap apVar, boolean z) {
        this.a = new WeakReference(dhdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override
    public final void a(mv2 mv2Var) {
        boolean z;
        dhd dhdVar = (dhd) this.a.get();
        if (dhdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = dhdVar.b;
        if (Looper.myLooper() == dhdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        n7f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (dhdVar.i(0)) {
                if (!mv2Var.c()) {
                    dhdVar.d(mv2Var, this.b, this.c);
                }
                if (dhdVar.j()) {
                    dhdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
