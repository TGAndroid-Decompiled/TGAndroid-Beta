package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class z92 implements h80 {
    public final o8[] a;
    public final ca2 b;

    public z92(ca2 ca2Var, o8[] o8VarArr) {
        this.b = ca2Var;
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
    public final void l(int i, int i2) {
        int i3;
        kw1 kw1Var = this.b.H;
        if (kw1Var != null) {
            kw1Var.getMessagesController().W4(i, kw1Var.a());
            TLRPC.ChatFull chatFull = kw1Var.s8;
            TLRPC.UserFull userFull = kw1Var.t8;
            if (userFull != null || chatFull != null) {
                kw1Var.i6();
                UndoView undoView = kw1Var.N3;
                if (undoView != null) {
                    long a = kw1Var.a();
                    TLRPC.User i4 = kw1Var.i();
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
    public final void B() {
    }
}
