package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class xed implements n55, o55 {
    public final yed a;

    public xed(yed yedVar) {
        this.a = yedVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        yed yedVar = this.a;
        f5f.h(yedVar.I);
        wsa wsaVar = yedVar.w;
        f5f.h(wsaVar);
        wsaVar.B(new wed(yedVar));
    }

    @Override
    public final void onConnectionFailed(av2 av2Var) {
        boolean z;
        yed yedVar = this.a;
        ReentrantLock reentrantLock = yedVar.b;
        reentrantLock.lock();
        try {
            if (yedVar.x && !av2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                yedVar.f();
                yedVar.b();
            } else {
                yedVar.g(av2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
