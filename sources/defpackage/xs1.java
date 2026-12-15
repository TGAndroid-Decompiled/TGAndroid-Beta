package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class xs1 extends tw1 {
    public final gw1 d;

    public xs1(gw1 gw1Var, Context context) {
        super(context);
        this.d = gw1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        gw1 gw1Var = this.d;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            ws1Var.invalidate();
        }
        if (getVisibility() != 8) {
            gw1Var.D7(true);
            FrameLayout frameLayout = gw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            gw1Var.K7();
            gw1Var.M7();
            View view = gw1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i == 8 && (frameLayout = this.d.R) != null) {
            frameLayout.setTranslationY(0.0f);
        }
    }
}
