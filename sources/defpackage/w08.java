package defpackage;

import android.animation.ValueAnimator;
public final class w08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b28 b;

    public w08(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.n2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                b28Var.n2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b28Var.V1 = floatValue;
                b28Var.T1.setTransitionProgress(floatValue);
                return;
        }
    }
}
