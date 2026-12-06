package defpackage;

import android.animation.ValueAnimator;
public final class zuc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cvc b;

    public zuc(cvc cvcVar, byte b) {
        this.a = b;
        this.b = cvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cvc cvcVar = this.b;
        switch (b) {
            case 0:
                cvcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cvcVar.invalidate();
                return;
            case 1:
                cvcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cvcVar.invalidate();
                return;
            case 2:
                cvcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cvcVar.invalidate();
                return;
            default:
                cvcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cvcVar.invalidate();
                return;
        }
    }
}
