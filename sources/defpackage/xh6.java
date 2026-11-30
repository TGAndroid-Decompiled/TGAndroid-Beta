package defpackage;

import java.util.TimerTask;
public final class xh6 extends TimerTask {
    public final byte a;
    public final yh6 b;

    public xh6(yh6 yh6Var, byte b) {
        this.a = b;
        this.b = yh6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new gb6(this, (byte) 7));
                return;
            default:
                if (this.b.U != null) {
                    gl.d3(new gb6(this, (byte) 8));
                    return;
                }
                return;
        }
    }
}
