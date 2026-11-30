package defpackage;

import android.animation.ValueAnimator;
public final class vx7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final az7 b;

    public vx7(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                az7Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az7Var.L1 = floatValue;
                az7Var.J1.setTransitionProgress(floatValue);
                return;
        }
    }
}
