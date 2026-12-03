package defpackage;

import android.animation.ValueAnimator;
public final class x08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c28 b;

    public x08(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.n2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                c28Var.n2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c28Var.V1 = floatValue;
                c28Var.T1.setTransitionProgress(floatValue);
                return;
        }
    }
}
