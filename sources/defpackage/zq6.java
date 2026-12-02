package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class zq6 implements Handler.Callback {
    public final Handler a;
    public final ar6 b;

    public zq6(ar6 ar6Var, iq6 iq6Var) {
        this.b = ar6Var;
        Handler q = hic.q(this);
        this.a = q;
        iq6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        ar6 ar6Var = this.b;
        qib qibVar = ar6Var.c1;
        if (this == ar6Var.Q1 && ar6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                ar6Var.M0 = true;
                return;
            }
            try {
                ar6Var.I0(j);
                imc imcVar = ar6Var.L1;
                if (!imcVar.equals(imc.d) && !imcVar.equals(ar6Var.M1)) {
                    ar6Var.M1 = imcVar;
                    qibVar.u(imcVar);
                }
                ar6Var.O0.e++;
                wkc wkcVar = ar6Var.f1;
                if (wkcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                wkcVar.e = 3;
                wkcVar.k.getClass();
                wkcVar.g = hic.T(SystemClock.elapsedRealtime());
                if (z && (surface = ar6Var.v1) != null) {
                    qibVar.t(surface);
                    ar6Var.y1 = true;
                }
                ar6Var.n0(j);
            } catch (f84 e) {
                ar6Var.N0 = e;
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
        String str = hic.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
