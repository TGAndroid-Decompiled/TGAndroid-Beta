package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class zq9 implements Runnable {
    public final byte a;
    public final jr9 b;
    public final et9 c;
    public final long d;

    public zq9(jr9 jr9Var, et9 et9Var, long j, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = et9Var;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jr9 jr9Var = this.b;
                jr9Var.c.post(new zq9(jr9Var, this.c, this.d, (byte) 1));
                return;
            default:
                jr9 jr9Var2 = this.b;
                et9 et9Var = this.c;
                long j = this.d;
                if (jr9Var2.V && jr9Var2.F == et9Var) {
                    mr9 mr9Var = jr9Var2.j;
                    mr9Var.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + jr9.y(j));
                    kt9 kt9Var = (kt9) jr9Var2.k.b;
                    Handler handler = kt9Var.i;
                    lh3 lh3Var = kt9Var.d;
                    Objects.requireNonNull(lh3Var);
                    handler.post(new bt9(lh3Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
