package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class yr9 implements Runnable {
    public final byte a;
    public final is9 b;
    public final vt9 c;
    public final long d;

    public yr9(is9 is9Var, vt9 vt9Var, long j, byte b) {
        this.a = b;
        this.b = is9Var;
        this.c = vt9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                is9 is9Var = this.b;
                is9Var.c.post(new yr9(is9Var, this.c, this.d, (byte) 1));
                return;
            default:
                is9 is9Var2 = this.b;
                vt9 vt9Var = this.c;
                long j = this.d;
                if (is9Var2.U && is9Var2.F == vt9Var) {
                    ms9 ms9Var = is9Var2.j;
                    ms9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + is9.x(j));
                    cu9 cu9Var = (cu9) is9Var2.k.b;
                    Handler handler = cu9Var.i;
                    uh4 uh4Var = cu9Var.d;
                    Objects.requireNonNull(uh4Var);
                    handler.post(new ba9(uh4Var, (byte) 20));
                    return;
                }
                return;
        }
    }
}
