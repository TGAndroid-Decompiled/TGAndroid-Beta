package defpackage;

import android.animation.ValueAnimator;
public final class xy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ez0 b;

    public xy0(ez0 ez0Var, byte b) {
        this.a = b;
        this.b = ez0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ez0 ez0Var = this.b;
        switch (b) {
            case 0:
                ez0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ez0Var.invalidate();
                return;
            case 1:
                ez0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                ez0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ez0Var.invalidate();
                return;
        }
    }
}
