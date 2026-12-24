package defpackage;

import android.animation.ValueAnimator;
public final class we9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final hf9 b;

    public we9(hf9 hf9Var, float f) {
        this.b = hf9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        hf9 hf9Var = this.b;
        hf9Var.p0 = floatValue;
        hf9Var.o0 = (1.0f - floatValue) * this.a;
        hf9Var.invalidate();
    }
}
