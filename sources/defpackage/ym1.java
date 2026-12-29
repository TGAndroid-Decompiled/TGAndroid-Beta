package defpackage;

import android.animation.ValueAnimator;
public final class ym1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yv1 b;
    public final pm1 c;

    public ym1(yv1 yv1Var, pm1 pm1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = pm1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pm1 pm1Var = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.ja = nm.M(30.0f) * floatValue;
                yv1Var.W7();
                pm1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.ja = nm.M(30.0f) * floatValue2;
                yv1Var.W7();
                yv1Var.Y7();
                pm1Var.setAlpha(floatValue2);
                return;
        }
    }
}
