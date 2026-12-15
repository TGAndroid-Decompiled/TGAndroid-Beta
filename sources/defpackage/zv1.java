package defpackage;

import android.animation.ValueAnimator;
public final class zv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ao7 b;

    public zv1(ao7 ao7Var, byte b) {
        this.a = b;
        this.b = ao7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ao7 ao7Var = this.b;
        switch (b) {
            case 0:
                ao7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ao7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ao7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
