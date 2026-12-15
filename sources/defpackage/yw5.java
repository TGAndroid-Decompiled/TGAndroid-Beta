package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class yw5 implements Runnable {
    public final byte a;
    public final r b;

    public yw5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        by9 by9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                by9 by9Var2 = rVar.S;
                if (by9Var2 != null && by9Var2.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = rVar.I0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        rVar.B();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                int i = r.N0;
                rVar.k();
                return;
            default:
                int i2 = r.N0;
                cy9 cy9Var = rVar.Q;
                if (cy9Var != null && (by9Var = rVar.S) != null) {
                    if (by9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (by9Var.e) {
                        cy9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
