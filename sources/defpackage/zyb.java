package defpackage;

import android.animation.ValueAnimator;
public final class zyb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bzb b;

    public zyb(bzb bzbVar, byte b) {
        this.a = b;
        this.b = bzbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bzb bzbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bzbVar.a.setStyleMorphProgress(floatValue);
                bzbVar.x = floatValue;
                bzbVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bzbVar.s = floatValue2;
                bzbVar.x = floatValue2;
                bzbVar.requestLayout();
                bzbVar.invalidate();
                return;
        }
    }
}
