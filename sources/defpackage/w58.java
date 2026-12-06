package defpackage;

import org.telegram.ui.LaunchActivity;
public final class w58 extends v58 {
    public final x58 k0;

    public w58(x58 x58Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = x58Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        kt3 kt3Var = launchActivity.y0;
        kt3Var.setScaleX(ul.T1(1.0f, 1.25f, f));
        kt3Var.setScaleY(ul.T1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        x58.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        kt3 kt3Var = launchActivity.y0;
        kt3Var.setScaleX(1.0f);
        kt3Var.setScaleY(1.0f);
    }
}
