package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class y3c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l4c b;

    public y3c(l4c l4cVar, byte b) {
        this.a = b;
        this.b = l4cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        l4c l4cVar = this.b;
        switch (b) {
            case 0:
                l4cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4cVar.a0 = floatValue;
                nsb nsbVar = l4cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                nsbVar.setVisibility(i);
                nsbVar.setAlpha(floatValue);
                nsbVar.setTranslationY((1.0f - floatValue) * (-hl.M(8.0f)));
                l4cVar.b(floatValue);
                int M = hl.M(100.0f) + hl.m + ((int) (hl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) l4cVar.r.getLayoutParams()).topMargin = M;
                View view = l4cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                l4cVar.h.requestLayout();
                return;
            default:
                l4cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
