package defpackage;

import java.util.TimerTask;
public final class zj6 extends TimerTask {
    public final byte a;
    public final ak6 b;

    public zj6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new f96(this, (byte) 12));
                return;
            default:
                if (this.b.U != null) {
                    gl.d3(new f96(this, (byte) 13));
                    return;
                }
                return;
        }
    }
}
