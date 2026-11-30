package defpackage;

import org.telegram.ui.Components.UndoView;
public final class wt1 implements Runnable {
    public final byte a;
    public final mu1 b;
    public final y57 c;

    public wt1(mu1 mu1Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = mu1Var;
        this.c = y57Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        y57 y57Var = this.c;
        mu1 mu1Var = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = mu1Var.a;
                cv1Var.h6();
                UndoView undoView = cv1Var.N3;
                if (undoView != null) {
                    if (cv1Var.a0.getVisibility() == 0 && cv1Var.T.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, y57Var.C0(), null, null, new wt1(mu1Var, y57Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                cv1 cv1Var2 = mu1Var.a;
                cv1Var2.mc = y57Var.e1();
                cv1Var2.nc = 0;
                return;
            default:
                cv1 cv1Var3 = mu1Var.a;
                if (cv1Var3.q5()) {
                    caa b2 = caa.b(y57Var.C0(), cv1Var3.l6, cv1Var3.F5, cv1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = cv1Var3.W6();
                    cv1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}
