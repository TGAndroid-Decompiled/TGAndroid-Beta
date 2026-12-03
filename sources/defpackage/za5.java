package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class za5 extends pc0 {
    public final dd5 V;

    public za5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = dd5Var;
    }

    @Override
    public final void c() {
        dd5 dd5Var = this.V;
        k5 k5Var = dd5Var.j1;
        ab5 ab5Var = dd5Var.h1;
        long dialogId = ab5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = yg7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            ab5Var.H(null, cr5.m(k5Var.a, 0, X1), cr5.m(k5Var.a, 1, X1), false);
        }
    }
}
