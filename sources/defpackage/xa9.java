package defpackage;

import android.animation.ValueAnimator;
public final class xa9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final ib9 b;

    public xa9(ib9 ib9Var, float f) {
        this.b = ib9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ib9 ib9Var = this.b;
        ib9Var.p0 = floatValue;
        ib9Var.o0 = (1.0f - floatValue) * this.a;
        ib9Var.invalidate();
    }
}
