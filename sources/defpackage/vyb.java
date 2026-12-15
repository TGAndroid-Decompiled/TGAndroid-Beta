package defpackage;

import android.animation.ValueAnimator;
public final class vyb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xyb b;

    public vyb(xyb xybVar, byte b) {
        this.a = b;
        this.b = xybVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xyb xybVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xybVar.a.setStyleMorphProgress(floatValue);
                xybVar.x = floatValue;
                xybVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xybVar.s = floatValue2;
                xybVar.x = floatValue2;
                xybVar.requestLayout();
                xybVar.invalidate();
                return;
        }
    }
}
