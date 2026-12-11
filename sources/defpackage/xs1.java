package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class xs1 extends tw1 {
    public final hw1 d;

    public xs1(hw1 hw1Var, Context context) {
        super(context);
        this.d = hw1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        hw1 hw1Var = this.d;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            ws1Var.invalidate();
        }
        if (getVisibility() != 8) {
            hw1Var.H7(true);
            FrameLayout frameLayout = hw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            hw1Var.O7();
            hw1Var.Q7();
            View view = hw1Var.fragmentView;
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
