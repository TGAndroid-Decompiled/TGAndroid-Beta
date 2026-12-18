package defpackage;

import android.animation.ValueAnimator;
public final class wj9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final hk9 b;

    public wj9(hk9 hk9Var, float f) {
        this.b = hk9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        hk9 hk9Var = this.b;
        hk9Var.s0 = floatValue;
        hk9Var.r0 = (1.0f - floatValue) * this.a;
        hk9Var.invalidate();
    }
}
