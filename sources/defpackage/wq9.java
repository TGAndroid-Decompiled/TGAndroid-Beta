package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class wq9 implements Runnable {
    public final byte a;
    public final gr9 b;
    public final ts9 c;
    public final long d;

    public wq9(gr9 gr9Var, ts9 ts9Var, long j, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = ts9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gr9 gr9Var = this.b;
                gr9Var.c.post(new wq9(gr9Var, this.c, this.d, (byte) 1));
                return;
            default:
                gr9 gr9Var2 = this.b;
                ts9 ts9Var = this.c;
                long j = this.d;
                if (gr9Var2.U && gr9Var2.F == ts9Var) {
                    kr9 kr9Var = gr9Var2.j;
                    kr9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + gr9.x(j));
                    at9 at9Var = (at9) gr9Var2.k.b;
                    Handler handler = at9Var.i;
                    bj4 bj4Var = at9Var.d;
                    Objects.requireNonNull(bj4Var);
                    handler.post(new j99(bj4Var, (byte) 18));
                    return;
                }
                return;
        }
    }
}
