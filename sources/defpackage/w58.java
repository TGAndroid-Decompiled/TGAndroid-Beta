package defpackage;

import java.util.TimerTask;
public final class w58 extends TimerTask {
    public final x58 a;

    public w58(x58 x58Var) {
        this.a = x58Var;
    }

    @Override
    public final void run() {
        x58 x58Var = this.a;
        if (x58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        x58Var.E = (int) (x58Var.E - (currentTimeMillis - x58Var.G));
        x58Var.G = currentTimeMillis;
        ol.d3(new v58(this, (byte) 0));
    }
}
