package defpackage;

import android.animation.ValueAnimator;
public final class zy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gz0 b;

    public zy0(gz0 gz0Var, byte b) {
        this.a = b;
        this.b = gz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gz0 gz0Var = this.b;
        switch (b) {
            case 0:
                gz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz0Var.invalidate();
                return;
            case 1:
                gz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                gz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz0Var.invalidate();
                return;
        }
    }
}
