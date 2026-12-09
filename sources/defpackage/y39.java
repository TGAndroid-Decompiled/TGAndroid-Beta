package defpackage;

import android.animation.ValueAnimator;
public final class y39 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d49 b;

    public y39(d49 d49Var, byte b) {
        this.a = b;
        this.b = d49Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d49 d49Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d49Var.R = floatValue;
                d49Var.r.setUseGyroscope(floatValue);
                return;
            default:
                d49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d49Var.e();
                return;
        }
    }
}
