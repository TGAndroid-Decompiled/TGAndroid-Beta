package defpackage;

import org.telegram.ui.LaunchActivity;
public final class x78 extends w78 {
    public final y78 k0;

    public x78(y78 y78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = y78Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        du3 du3Var = launchActivity.y0;
        du3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        du3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        y78.a(this.k0);
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        du3 du3Var = launchActivity.y0;
        du3Var.setScaleX(1.0f);
        du3Var.setScaleY(1.0f);
    }
}
