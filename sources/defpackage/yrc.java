package defpackage;

import android.animation.ValueAnimator;
public final class yrc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final otc b;

    public yrc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                otcVar.O0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                otcVar.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                otcVar.W0();
                return;
        }
    }
}
