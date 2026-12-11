package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class x92 implements h80 {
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
    public final void p(int i, int i2) {
        int i3;
        hw1 hw1Var = this.b.H;
        if (hw1Var != null) {
            hw1Var.getMessagesController().W4(i, hw1Var.a());
            TLRPC.ChatFull chatFull = hw1Var.s8;
            TLRPC.UserFull userFull = hw1Var.t8;
            if (userFull != null || chatFull != null) {
                hw1Var.j6();
                UndoView undoView = hw1Var.N3;
                if (undoView != null) {
                    long a = hw1Var.a();
                    TLRPC.User i4 = hw1Var.i();
                    if (userFull != null) {
                        i3 = userFull.ttl_period;
                    } else {
                        i3 = chatFull.ttl_period;
                    }
                    undoView.k(a, i2, i4, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    @Override
    public final void v() {
    }
}
