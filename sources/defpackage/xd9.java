package defpackage;

import android.os.SystemClock;
public final class xd9 implements Runnable {
    public final byte a;
    public final zd9 b;

    public xd9(zd9 zd9Var, byte b) {
        this.a = b;
        this.b = zd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zd9 zd9Var = this.b;
        switch (b) {
            case 0:
                zd9Var.s0 = false;
                zd9Var.A0 = false;
                zd9Var.w0 = SystemClock.elapsedRealtime();
                zd9Var.v0 = true;
                zd9Var.x0 = false;
                zd9Var.K.c(false);
                zd9Var.L.c(false);
                zd9Var.M.c(false);
                ((gjb) zd9Var.a).e(true);
                return;
            case 1:
                zd9Var.R = System.currentTimeMillis();
                zd9Var.S = 0L;
                zd9Var.s0 = true;
                ((gjb) zd9Var.a).a.K0.a(0L, true);
                return;
            case 2:
                if (!zd9Var.s0 && !zd9Var.b()) {
                    if (!((gjb) zd9Var.a).a.Z()) {
                        zd9Var.x0 = false;
                        zd9Var.K.c(false);
                        zd9Var.L.c(false);
                        zd9Var.M.c(false);
                        return;
                    }
                    zd9Var.A0 = true;
                    zd9Var.B0 = true;
                    ((gjb) zd9Var.a).f(new xd9(zd9Var, (byte) 4), true);
                    return;
                }
                return;
            case 3:
                if (!zd9Var.s0 && !zd9Var.b()) {
                    ljb ljbVar = ((gjb) zd9Var.a).a.C0;
                    if (ljbVar != null) {
                        ljbVar.toggleDual();
                    }
                    zd9Var.d(360.0f);
                    zd9Var.x0 = false;
                    zd9Var.K.c(false);
                    zd9Var.L.c(false);
                    zd9Var.M.c(false);
                    return;
                }
                return;
            default:
                zd9Var.R = System.currentTimeMillis();
                zd9Var.s0 = true;
                yd9 yd9Var = zd9Var.a;
                zd9Var.S = 0L;
                ((gjb) yd9Var).a.K0.a(0L, true);
                return;
        }
    }
}
