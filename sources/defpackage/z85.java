package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class z85 implements Runnable {
    public final lb5 a;

    public z85(lb5 lb5Var) {
        this.a = lb5Var;
    }

    @Override
    public final void run() {
        int i;
        lb5 lb5Var = this.a;
        xpa xpaVar = lb5Var.N1;
        ta5 ta5Var = lb5Var.O1;
        if (ta5Var != null && !lb5Var.J) {
            ed2 ed2Var = lb5Var.T2;
            if (ed2Var != null) {
                i = ed2Var.b.schedule_date;
            } else {
                i = lb5Var.c4;
            }
            if (i != 0) {
                int currentTime = i - ConnectionsManager.getInstance(lb5Var.n1.a).getCurrentTime();
                if (currentTime >= 86400) {
                    ta5Var.l(xd6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                } else {
                    ta5Var.l(hl.k0(Math.abs(currentTime)), false);
                    if (currentTime < 0 && xpaVar.getTag() == null) {
                        xpaVar.setTag(1);
                        xpaVar.l(xd6.M0(2131743085, null), false);
                    }
                }
                lb5Var.P1.l(xd6.W(3, i, true), false);
                hl.e3(lb5Var.o4, 1000L);
            }
        }
    }
}
