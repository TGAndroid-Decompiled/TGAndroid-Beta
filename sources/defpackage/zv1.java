package defpackage;

import android.animation.ValueAnimator;
public final class zv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xn7 b;

    public zv1(xn7 xn7Var, byte b) {
        this.a = b;
        this.b = xn7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xn7 xn7Var = this.b;
        switch (b) {
            case 0:
                xn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
