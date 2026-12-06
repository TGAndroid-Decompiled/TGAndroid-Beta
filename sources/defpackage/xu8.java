package defpackage;

import android.animation.ValueAnimator;
public final class xu8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cv8 b;

    public xu8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                cv8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.invalidate();
                return;
            case 1:
                cv8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = cv8Var.J + ul.M(28.0f);
                float M2 = cv8Var.K + ul.M(52.0f);
                float f = cv8Var.E;
                cv8Var.H = M - (M * f);
                cv8Var.I = M2 - (f * M2);
                cv8Var.invalidate();
                return;
            case 2:
                cv8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (ul.q.x - ul.M(36.0f)) - ul.M(52.0f);
                av8 av8Var = cv8Var.c;
                av8Var.getLayoutParams().width = ul.M(52.0f) + ((int) (M3 * cv8Var.F));
                av8Var.requestLayout();
                return;
            default:
                cv8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.e();
                return;
        }
    }
}
