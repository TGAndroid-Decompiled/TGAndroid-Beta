package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
public final class wgd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public wgd(bhd bhdVar, ap apVar, boolean z) {
        this.a = new WeakReference(bhdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override
    public final void a(mv2 mv2Var) {
        boolean z;
        bhd bhdVar = (bhd) this.a.get();
        if (bhdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = bhdVar.b;
        if (Looper.myLooper() == bhdVar.a.o.h) {
            z = true;
        } else {
            z = false;
        }
        l7f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", z);
        reentrantLock.lock();
        try {
            if (bhdVar.i(0)) {
                if (!mv2Var.c()) {
                    bhdVar.d(mv2Var, this.b, this.c);
                }
                if (bhdVar.j()) {
                    bhdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
