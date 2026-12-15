package defpackage;

import android.animation.ValueAnimator;
public final class zc9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final kd9 b;

    public zc9(kd9 kd9Var, float f) {
        this.b = kd9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        kd9 kd9Var = this.b;
        kd9Var.p0 = floatValue;
        kd9Var.o0 = (1.0f - floatValue) * this.a;
        kd9Var.invalidate();
    }
}
