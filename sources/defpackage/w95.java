package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class w95 implements Runnable {
    public final jc5 a;

    public w95(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override
    public final void run() {
        int i;
        jc5 jc5Var = this.a;
        ara araVar = jc5Var.J1;
        qb5 qb5Var = jc5Var.K1;
        if (qb5Var != null && !jc5Var.I) {
            yd2 yd2Var = jc5Var.P2;
            if (yd2Var != null) {
                i = yd2Var.b.schedule_date;
            } else {
                i = jc5Var.Y3;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(jc5Var.j1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    qb5Var.l(ue6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    qb5Var.l(gl.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && araVar.getTag() == null) {
                        araVar.setTag(1);
                        araVar.l(ue6.M0(2131743085, null), false);
                    }
                }
                jc5Var.L1.l(ue6.W(3, i, true), false);
                gl.e3(jc5Var.k4, 1000L);
            }
        }
    }
}
