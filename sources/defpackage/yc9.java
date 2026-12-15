package defpackage;

import android.animation.ValueAnimator;
public final class yc9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final jd9 b;

    public yc9(jd9 jd9Var, float f) {
        this.b = jd9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        jd9 jd9Var = this.b;
        jd9Var.p0 = floatValue;
        jd9Var.o0 = (1.0f - floatValue) * this.a;
        jd9Var.invalidate();
    }
}
