package defpackage;

import android.animation.ValueAnimator;
public final class x09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c19 b;

    public x09(c19 c19Var, byte b) {
        this.a = b;
        this.b = c19Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c19 c19Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c19Var.R = floatValue;
                c19Var.r.setUseGyroscope(floatValue);
                return;
            default:
                c19Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c19Var.e();
                return;
        }
    }
}
