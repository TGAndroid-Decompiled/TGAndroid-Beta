package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class y5c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l6c b;

    public y5c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                l6cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l6cVar.a0 = floatValue;
                mub mubVar = l6cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                mubVar.setVisibility(i);
                mubVar.setAlpha(floatValue);
                mubVar.setTranslationY((1.0f - floatValue) * (-pl.M(8.0f)));
                l6cVar.b(floatValue);
                int M = pl.M(100.0f) + pl.m + ((int) (pl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) l6cVar.r.getLayoutParams()).topMargin = M;
                View view = l6cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                l6cVar.h.requestLayout();
                return;
            default:
                l6cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
