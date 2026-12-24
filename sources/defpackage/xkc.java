package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class xkc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jlc b;

    public xkc(jlc jlcVar, byte b) {
        this.a = b;
        this.b = jlcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        jlc jlcVar = this.b;
        switch (b) {
            case 0:
                jlcVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jlcVar.d0 = floatValue;
                b9c b9cVar = jlcVar.V;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                b9cVar.setVisibility(i);
                b9cVar.setAlpha(floatValue);
                b9cVar.setTranslationY((1.0f - floatValue) * (-cn.M(8.0f)));
                jlcVar.b(floatValue);
                int M = cn.M(100.0f) + cn.m + ((int) (cn.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) jlcVar.r.getLayoutParams()).topMargin = M;
                View view = jlcVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                jlcVar.h.requestLayout();
                return;
            default:
                jlcVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
