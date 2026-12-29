package defpackage;

import org.telegram.ui.Components.UndoView;
public final class yu1 implements Runnable {
    public final byte a;
    public final kv1 b;
    public final dc7 c;

    public yu1(kv1 kv1Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = kv1Var;
        this.c = dc7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        dc7 dc7Var = this.c;
        kv1 kv1Var = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = kv1Var.a;
                yv1Var.o6();
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    if (yv1Var.e0.getVisibility() == 0 && yv1Var.X.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, dc7Var.F0(), null, null, new yu1(kv1Var, dc7Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                yv1 yv1Var2 = kv1Var.a;
                yv1Var2.Gc = dc7Var.j1();
                yv1Var2.Hc = 0;
                return;
            default:
                yv1 yv1Var3 = kv1Var.a;
                if (yv1Var3.y5()) {
                    mha c = mha.c(dc7Var.F0(), yv1Var3.q6, yv1Var3.K5, yv1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    c.K = yv1Var3.h7();
                    yv1Var3.getSendMessagesHelper().q0(c);
                    return;
                }
                return;
        }
    }
}
