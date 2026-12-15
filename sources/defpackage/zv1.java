package defpackage;

import android.animation.ValueAnimator;
public final class zv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final un7 b;

    public zv1(un7 un7Var, byte b) {
        this.a = b;
        this.b = un7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        un7 un7Var = this.b;
        switch (b) {
            case 0:
                un7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                un7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                un7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
