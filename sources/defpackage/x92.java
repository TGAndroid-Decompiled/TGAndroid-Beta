package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class x92 implements i80 {
    public final o8[] a;
    public final aa2 b;

    public x92(aa2 aa2Var, o8[] o8VarArr) {
        this.b = aa2Var;
        this.a = o8VarArr;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void v(int i, int i2) {
        int i3;
        gw1 gw1Var = this.b.H;
        if (gw1Var != null) {
            gw1Var.getMessagesController().W4(i, gw1Var.a());
            TLRPC.ChatFull chatFull = gw1Var.s8;
            TLRPC.UserFull userFull = gw1Var.t8;
            if (userFull != null || chatFull != null) {
                gw1Var.h6();
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    long a = gw1Var.a();
                    TLRPC.User h = gw1Var.h();
                    if (userFull != null) {
                        i3 = userFull.ttl_period;
                    } else {
                        i3 = chatFull.ttl_period;
                    }
                    undoView.k(a, i2, h, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    @Override
    public final void w() {
    }
}
