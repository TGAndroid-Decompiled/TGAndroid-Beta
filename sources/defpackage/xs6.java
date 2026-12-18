package defpackage;

import java.util.TimerTask;
public final class xs6 extends TimerTask {
    public final byte a;
    public final ys6 b;

    public xs6(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cm.f3(new nd6(this, (byte) 14));
                return;
            default:
                if (this.b.a0 != null) {
                    cm.f3(new nd6(this, (byte) 15));
                    return;
                }
                return;
        }
    }
}
