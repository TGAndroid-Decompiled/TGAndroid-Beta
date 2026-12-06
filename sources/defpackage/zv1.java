package defpackage;

import android.animation.ValueAnimator;
public final class zv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final em7 b;

    public zv1(em7 em7Var, byte b) {
        this.a = b;
        this.b = em7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        em7 em7Var = this.b;
        switch (b) {
            case 0:
                em7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                em7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                em7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
