package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class z85 extends sc0 {
    public final db5 V;

    public z85(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = db5Var;
    }

    @Override
    public final void c() {
        db5 db5Var = this.V;
        k5 k5Var = db5Var.n1;
        a95 a95Var = db5Var.l1;
        long dialogId = a95Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User Y1 = ye7.t1(k5Var.a).Y1(Long.valueOf(dialogId));
            a95Var.H(null, ep5.m(k5Var.a, 0, Y1), ep5.m(k5Var.a, 1, Y1), false);
        }
    }
}
