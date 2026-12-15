package defpackage;

import android.animation.ValueAnimator;
public final class yr8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bs8 b;

    public yr8(bs8 bs8Var, byte b) {
        this.a = b;
        this.b = bs8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bs8 bs8Var = this.b;
        switch (b) {
            case 0:
                bs8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs8Var.c(true);
                return;
            default:
                bs8Var.getClass();
                bs8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs8Var.c(true);
                return;
        }
    }
}
