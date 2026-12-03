package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class x5c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k6c b;

    public x5c(k6c k6cVar, byte b) {
        this.a = b;
        this.b = k6cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        k6c k6cVar = this.b;
        switch (b) {
            case 0:
                k6cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6cVar.a0 = floatValue;
                mub mubVar = k6cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                mubVar.setVisibility(i);
                mubVar.setAlpha(floatValue);
                mubVar.setTranslationY((1.0f - floatValue) * (-ol.M(8.0f)));
                k6cVar.b(floatValue);
                int M = ol.M(100.0f) + ol.m + ((int) (ol.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) k6cVar.r.getLayoutParams()).topMargin = M;
                View view = k6cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                k6cVar.h.requestLayout();
                return;
            default:
                k6cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
