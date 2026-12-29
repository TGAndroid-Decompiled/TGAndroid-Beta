package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ze5 extends td0 {
    public final og5 b0;

    public ze5(og5 og5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = og5Var;
    }

    @Override
    public final void c() {
        og5 og5Var = this.b0;
        j5 j5Var = og5Var.m1;
        af5 af5Var = og5Var.k1;
        long dialogId = af5Var.getDialogId();
        if (dialogId > 0) {
            k2d b2 = mk7.w1(j5Var.a).b2(Long.valueOf(dialogId));
            af5Var.H(null, au5.m(j5Var.a, 0, b2), au5.m(j5Var.a, 1, b2), false);
        }
    }
}
