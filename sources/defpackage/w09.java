package defpackage;

import android.animation.ValueAnimator;
public final class w09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b19 b;

    public w09(b19 b19Var, byte b) {
        this.a = b;
        this.b = b19Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b19Var.R = floatValue;
                b19Var.r.setUseGyroscope(floatValue);
                return;
            default:
                b19Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b19Var.e();
                return;
        }
    }
}
