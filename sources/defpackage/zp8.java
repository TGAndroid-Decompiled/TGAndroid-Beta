package defpackage;

import android.animation.ValueAnimator;
public final class zp8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iq8 b;

    public zp8(iq8 iq8Var, byte b) {
        this.a = b;
        this.b = iq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iq8 iq8Var = this.b;
        switch (b) {
            case 0:
                iq8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                iq8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
