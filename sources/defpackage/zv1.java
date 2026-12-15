package defpackage;

import android.animation.ValueAnimator;
public final class zv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yn7 b;

    public zv1(yn7 yn7Var, byte b) {
        this.a = b;
        this.b = yn7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yn7 yn7Var = this.b;
        switch (b) {
            case 0:
                yn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                yn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                yn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
