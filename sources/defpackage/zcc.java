package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class zcc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ldc b;

    public zcc(ldc ldcVar, byte b) {
        this.a = b;
        this.b = ldcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        ldc ldcVar = this.b;
        switch (b) {
            case 0:
                ldcVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ldcVar.a0 = floatValue;
                f1c f1cVar = ldcVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                f1cVar.setVisibility(i);
                f1cVar.setAlpha(floatValue);
                f1cVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                ldcVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) ldcVar.r.getLayoutParams()).topMargin = M;
                View view = ldcVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                ldcVar.h.requestLayout();
                return;
            default:
                ldcVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
