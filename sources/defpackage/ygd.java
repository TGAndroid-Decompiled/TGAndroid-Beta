package defpackage;

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
public final class ygd implements f65, g65 {
    public final zgd a;

    public ygd(zgd zgdVar) {
        this.a = zgdVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        zgd zgdVar = this.a;
        j7f.h(zgdVar.I);
        iua iuaVar = zgdVar.w;
        j7f.h(iuaVar);
        iuaVar.B(new xgd(zgdVar));
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        boolean z;
        zgd zgdVar = this.a;
        ReentrantLock reentrantLock = zgdVar.b;
        reentrantLock.lock();
        try {
            if (zgdVar.x && !mv2Var.b()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                zgdVar.e();
                zgdVar.b();
            } else {
                zgdVar.f(mv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
