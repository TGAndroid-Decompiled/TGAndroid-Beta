package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class yq6 implements Handler.Callback {
    public final Handler a;
    public final zq6 b;

    public yq6(zq6 zq6Var, hq6 hq6Var) {
        this.b = zq6Var;
        Handler q = gic.q(this);
        this.a = q;
        hq6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        zq6 zq6Var = this.b;
        pib pibVar = zq6Var.c1;
        if (this == zq6Var.Q1 && zq6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                zq6Var.M0 = true;
                return;
            }
            try {
                zq6Var.I0(j);
                hmc hmcVar = zq6Var.L1;
                if (!hmcVar.equals(hmc.d) && !hmcVar.equals(zq6Var.M1)) {
                    zq6Var.M1 = hmcVar;
                    pibVar.u(hmcVar);
                }
                zq6Var.O0.e++;
                vkc vkcVar = zq6Var.f1;
                if (vkcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                vkcVar.e = 3;
                vkcVar.k.getClass();
                vkcVar.g = gic.T(SystemClock.elapsedRealtime());
                if (z && (surface = zq6Var.v1) != null) {
                    pibVar.t(surface);
                    zq6Var.y1 = true;
                }
                zq6Var.n0(j);
            } catch (f84 e) {
                zq6Var.N0 = e;
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = gic.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
