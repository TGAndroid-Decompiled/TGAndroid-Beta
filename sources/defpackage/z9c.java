package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class z9c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lac b;

    public z9c(lac lacVar, byte b) {
        this.a = b;
        this.b = lacVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        lac lacVar = this.b;
        switch (b) {
            case 0:
                lacVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lacVar.a0 = floatValue;
                lyb lybVar = lacVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                lybVar.setVisibility(i);
                lybVar.setAlpha(floatValue);
                lybVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                lacVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) lacVar.r.getLayoutParams()).topMargin = M;
                View view = lacVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                lacVar.h.requestLayout();
                return;
            default:
                lacVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
