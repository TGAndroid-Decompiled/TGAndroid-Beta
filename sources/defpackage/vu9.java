package defpackage;

import android.os.Handler;
public final class vu9 implements Runnable {
    public final byte a;
    public final cv9 b;
    public final fv9 c;

    public vu9(cv9 cv9Var, fv9 fv9Var, byte b) {
        this.a = b;
        this.b = cv9Var;
        this.c = fv9Var;
    }

    @Override
    public final void run() {
        lv9 lv9Var;
        switch (this.a) {
            case 0:
                cv9 cv9Var = this.b;
                fv9 fv9Var = this.c;
                cv9Var.getClass();
                vu9 vu9Var = new vu9(cv9Var, fv9Var, (byte) 3);
                Handler handler = cv9Var.n;
                if (handler != null) {
                    handler.post(vu9Var);
                    return;
                }
                return;
            case 1:
                cv9 cv9Var2 = this.b;
                fv9 fv9Var2 = this.c;
                cv9Var2.getClass();
                vu9 vu9Var2 = new vu9(cv9Var2, fv9Var2, (byte) 2);
                Handler handler2 = cv9Var2.n;
                if (handler2 != null) {
                    handler2.post(vu9Var2);
                    return;
                }
                return;
            case 2:
                cv9 cv9Var3 = this.b;
                fv9 fv9Var3 = this.c;
                if (cv9Var3.U && !cv9Var3.Y && cv9Var3.w == fv9Var3) {
                    cv9Var3.f();
                    if (cv9Var3.h0 == 0) {
                        cv9Var3.h0 = fv9Var3.e;
                    }
                    gv9 gv9Var = cv9Var3.j;
                    gv9Var.b("common A/V start completed: segmentElapsedMs=" + cv9.y(cv9Var3.E0));
                    ww9 ww9Var = (ww9) cv9Var3.k.b;
                    ww9Var.i.post(new gw9(ww9Var, (byte) 2));
                    return;
                }
                return;
            default:
                cv9 cv9Var4 = this.b;
                fv9 fv9Var4 = this.c;
                if (cv9Var4.U && !cv9Var4.Y && cv9Var4.w == fv9Var4 && cv9Var4.z != null && (lv9Var = cv9Var4.v) != null) {
                    try {
                        long j = fv9Var4.F;
                        if (j > 0) {
                            lv9Var.p = j;
                            lv9Var.Q = -1L;
                            lv9Var.R = 0L;
                            lv9Var.S = -1L;
                            lv9Var.q = Long.MAX_VALUE;
                            lv9Var.t0 = true;
                            gv9 gv9Var2 = cv9Var4.j;
                            gv9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + cv9.y(cv9Var4.E0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        cv9Var4.f();
                        cv9Var4.N(e);
                        return;
                    }
                }
                return;
        }
    }
}
