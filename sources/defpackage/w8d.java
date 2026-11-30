package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class w8d implements h15, i15 {
    public final x8d a;

    public w8d(x8d x8dVar) {
        this.a = x8dVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        x8d x8dVar = this.a;
        vye.h(x8dVar.I);
        jna jnaVar = x8dVar.w;
        vye.h(jnaVar);
        jnaVar.B(new v8d(x8dVar));
    }

    @Override
    public final void onConnectionFailed(ft2 ft2Var) {
        boolean z;
        x8d x8dVar = this.a;
        ReentrantLock reentrantLock = x8dVar.b;
        reentrantLock.lock();
        try {
            if (x8dVar.x && !ft2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                x8dVar.f();
                x8dVar.b();
            } else {
                x8dVar.g(ft2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
