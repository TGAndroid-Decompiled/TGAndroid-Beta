package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class yw9 implements Runnable {
    public final byte a;
    public final ix9 b;
    public final cz9 c;
    public final long d;

    public yw9(ix9 ix9Var, cz9 cz9Var, long j, byte b) {
        this.a = b;
        this.b = ix9Var;
        this.c = cz9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ix9 ix9Var = this.b;
                ix9Var.c.post(new yw9(ix9Var, this.c, this.d, (byte) 1));
                return;
            default:
                ix9 ix9Var2 = this.b;
                cz9 cz9Var = this.c;
                long j = this.d;
                if (ix9Var2.V && ix9Var2.F == cz9Var) {
                    lx9 lx9Var = ix9Var2.j;
                    lx9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + ix9.y(j));
                    iz9 iz9Var = (iz9) ix9Var2.k.b;
                    Handler handler = iz9Var.i;
                    nk4 nk4Var = iz9Var.d;
                    Objects.requireNonNull(nk4Var);
                    handler.post(new zy9(nk4Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
