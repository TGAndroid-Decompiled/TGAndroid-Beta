package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class zb2 implements t90 {
    public final o8[] a;
    public final cc2 b;

    public zb2(cc2 cc2Var, o8[] o8VarArr) {
        this.b = cc2Var;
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
    public final void f(int i, int i2) {
        int i3;
        wx1 wx1Var = this.b.K;
        if (wx1Var != null) {
            wx1Var.getMessagesController().b5(i, wx1Var.a());
            TLRPC.ChatFull chatFull = wx1Var.x8;
            TLRPC.UserFull userFull = wx1Var.y8;
            if (userFull != null || chatFull != null) {
                wx1Var.o6();
                UndoView undoView = wx1Var.R3;
                if (undoView != null) {
                    long a = wx1Var.a();
                    TLRPC.User j = wx1Var.j();
                    if (userFull != null) {
                        i3 = userFull.ttl_period;
                    } else {
                        i3 = chatFull.ttl_period;
                    }
                    undoView.k(a, i2, j, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    @Override
    public final void l() {
    }
}
