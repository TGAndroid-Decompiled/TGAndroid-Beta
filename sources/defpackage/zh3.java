package defpackage;

import android.animation.ValueAnimator;
public final class zh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ki3 b;

    public zh3(ki3 ki3Var, byte b) {
        this.a = b;
        this.b = ki3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ki3 ki3Var = this.b;
        switch (b) {
            case 0:
                ki3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3Var.invalidate();
                return;
            case 1:
                ki3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3Var.invalidate();
                return;
            default:
                ki3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3Var.invalidate();
                return;
        }
    }
}
