package defpackage;

import android.animation.ValueAnimator;
public final class wwb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xwb b;

    public wwb(xwb xwbVar, byte b) {
        this.a = b;
        this.b = xwbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xwb xwbVar = this.b;
        switch (b) {
            case 0:
                xwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.invalidate();
                return;
            case 1:
                xwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.invalidate();
                return;
            case 2:
                xwbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.s = floatValue;
                xwbVar.x = (int) ((xwbVar.h * floatValue) + 0.0f);
                xwbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.w = floatValue2;
                int i = xwbVar.r;
                xwbVar.y = i + ((int) Math.ceil((xwbVar.n - i) * floatValue2));
                xwbVar.invalidate();
                return;
        }
    }
}
