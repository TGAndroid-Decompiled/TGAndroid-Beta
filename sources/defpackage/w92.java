package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class w92 implements i80 {
    public final o8[] a;
    public final z92 b;

    public w92(z92 z92Var, o8[] o8VarArr) {
        this.b = z92Var;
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
    public final void j(int i, int i2) {
        int i3;
        zv1 zv1Var = this.b.H;
        if (zv1Var != null) {
            zv1Var.getMessagesController().Y4(i, zv1Var.a());
            TLRPC.ChatFull chatFull = zv1Var.u8;
            TLRPC.UserFull userFull = zv1Var.v8;
            if (userFull != null || chatFull != null) {
                zv1Var.h6();
                UndoView undoView = zv1Var.O3;
                if (undoView != null) {
                    long a = zv1Var.a();
                    TLRPC.User i4 = zv1Var.i();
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
    public final void I() {
    }
}
