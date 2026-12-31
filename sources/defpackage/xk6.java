package defpackage;

import java.util.TimerTask;
public final class xk6 extends TimerTask {
    public final byte a;
    public final yk6 b;

    public xk6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new zv5(this, (byte) 21));
                return;
            default:
                if (this.b.a0 != null) {
                    pm.h3(new zv5(this, (byte) 22));
                    return;
                }
                return;
        }
    }
}
