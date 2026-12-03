package defpackage;

import org.telegram.ui.Components.UndoView;
public final class wu1 implements Runnable {
    public final byte a;
    public final mv1 b;
    public final u87 c;

    public wu1(mv1 mv1Var, u87 u87Var, byte b) {
        this.a = b;
        this.b = mv1Var;
        this.c = u87Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        u87 u87Var = this.c;
        mv1 mv1Var = this.b;
        switch (b) {
            case 0:
                cw1 cw1Var = mv1Var.a;
                cw1Var.i6();
                UndoView undoView = cw1Var.N3;
                if (undoView != null) {
                    if (cw1Var.a0.getVisibility() == 0 && cw1Var.T.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, u87Var.C0(), null, null, new wu1(mv1Var, u87Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                cw1 cw1Var2 = mv1Var.a;
                cw1Var2.pc = u87Var.f1();
                cw1Var2.qc = 0;
                return;
            default:
                cw1 cw1Var3 = mv1Var.a;
                if (cw1Var3.r5()) {
                    bda b2 = bda.b(u87Var.C0(), cw1Var3.l6, cw1Var3.F5, cw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = cw1Var3.X6();
                    cw1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}
