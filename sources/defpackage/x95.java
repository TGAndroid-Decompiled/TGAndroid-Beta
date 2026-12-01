package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class x95 implements Runnable {
    public final jc5 a;

    public x95(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override
    public final void run() {
        int i;
        jc5 jc5Var = this.a;
        dra draVar = jc5Var.J1;
        rb5 rb5Var = jc5Var.K1;
        if (rb5Var != null && !jc5Var.I) {
            yd2 yd2Var = jc5Var.P2;
            if (yd2Var != null) {
                i = yd2Var.b.schedule_date;
            } else {
                i = jc5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(jc5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    rb5Var.l(ve6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    rb5Var.l(gl.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && draVar.getTag() == null) {
                        draVar.setTag(1);
                        draVar.l(ve6.M0(2131743085, null), false);
                    }
                }
                jc5Var.L1.l(ve6.W(3, i, true), false);
                gl.e3(jc5Var.k4, 1000L);
            }
        }
    }
}
