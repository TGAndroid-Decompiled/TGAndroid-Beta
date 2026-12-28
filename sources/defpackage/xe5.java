package defpackage;

import org.telegram.ui.LaunchActivity;
public final class xe5 extends td0 {
    public final mg5 b0;

    public xe5(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = mg5Var;
    }

    @Override
    public final void c() {
        mg5 mg5Var = this.b0;
        j5 j5Var = mg5Var.m1;
        ye5 ye5Var = mg5Var.k1;
        long dialogId = ye5Var.getDialogId();
        if (dialogId > 0) {
            qzc b2 = gj7.w1(j5Var.a).b2(Long.valueOf(dialogId));
            ye5Var.H(null, yt5.m(j5Var.a, 0, b2), yt5.m(j5Var.a, 1, b2), false);
        }
    }
}
