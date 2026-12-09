package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class zs1 extends ww1 {
    public final kw1 d;

    public zs1(kw1 kw1Var, Context context) {
        super(context);
        this.d = kw1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        kw1 kw1Var = this.d;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            ys1Var.invalidate();
        }
        if (getVisibility() != 8) {
            kw1Var.G7(true);
            FrameLayout frameLayout = kw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            kw1Var.N7();
            kw1Var.P7();
            View view = kw1Var.fragmentView;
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
