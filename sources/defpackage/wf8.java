package defpackage;

import org.telegram.ui.LaunchActivity;
public final class wf8 extends vf8 {
    public final xf8 n0;

    public wf8(xf8 xf8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = xf8Var;
    }

    @Override
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vx3 vx3Var = launchActivity.B0;
        vx3Var.setScaleX(an.V1(1.0f, 1.25f, f));
        vx3Var.setScaleY(an.V1(1.0f, 1.25f, f));
    }

    @Override
    public final void j() {
        xf8.a(this.n0);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vx3 vx3Var = launchActivity.B0;
        vx3Var.setScaleX(1.0f);
        vx3Var.setScaleY(1.0f);
    }
}
