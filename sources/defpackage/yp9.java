package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class yp9 implements Runnable {
    public final byte a;
    public final iq9 b;
    public final ur9 c;
    public final long d;

    public yp9(iq9 iq9Var, ur9 ur9Var, long j, byte b) {
        this.a = b;
        this.b = iq9Var;
        this.c = ur9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                iq9 iq9Var = this.b;
                iq9Var.c.post(new yp9(iq9Var, this.c, this.d, (byte) 1));
                return;
            default:
                iq9 iq9Var2 = this.b;
                ur9 ur9Var = this.c;
                long j = this.d;
                if (iq9Var2.U && iq9Var2.F == ur9Var) {
                    mq9 mq9Var = iq9Var2.j;
                    mq9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + iq9.x(j));
                    bs9 bs9Var = (bs9) iq9Var2.k.b;
                    Handler handler = bs9Var.i;
                    dj4 dj4Var = bs9Var.d;
                    Objects.requireNonNull(dj4Var);
                    handler.post(new j89(dj4Var, (byte) 19));
                    return;
                }
                return;
        }
    }
}
