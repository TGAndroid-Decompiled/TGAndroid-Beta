package defpackage;

import android.animation.ValueAnimator;
public final class xyb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zyb b;

    public xyb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zybVar.a.setStyleMorphProgress(floatValue);
                zybVar.x = floatValue;
                zybVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zybVar.s = floatValue2;
                zybVar.x = floatValue2;
                zybVar.requestLayout();
                zybVar.invalidate();
                return;
        }
    }
}
