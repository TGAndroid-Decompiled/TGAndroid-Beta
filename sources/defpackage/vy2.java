package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class vy2 implements View.OnClickListener {
    public final byte a;
    public final iz2 b;

    public vy2(iz2 iz2Var, byte b) {
        this.a = b;
        this.b = iz2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        iz2 iz2Var = this.b;
        switch (b) {
            case 0:
                iz2Var.K = false;
                iz2Var.z.invalidate();
                iz2Var.b();
                return;
            case 1:
                Activity activity = iz2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(5)));
                }
                iz2Var.K = false;
                iz2Var.z.invalidate();
                iz2Var.b();
                return;
            case 2:
                gz2 gz2Var = iz2Var.l;
                if (gz2Var != null) {
                    gz2Var.M();
                }
                iz2Var.d();
                return;
            default:
                gz2 gz2Var2 = iz2Var.l;
                if (gz2Var2 != null) {
                    gz2Var2.q();
                }
                iz2Var.d();
                return;
        }
    }
}
