package defpackage;

import android.animation.ValueAnimator;
public final class wi6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dm6 b;

    public wi6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dm6Var.c.setAlpha(floatValue);
                dm6Var.c.setTranslationY((1.0f - floatValue) * pl.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dm6Var.c.setAlpha(floatValue2);
                dm6Var.c.setTranslationY((1.0f - floatValue2) * pl.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                dm6Var.W.setScaleX(f);
                dm6Var.W.setScaleY(f);
                dm6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
