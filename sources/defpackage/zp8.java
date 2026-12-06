package defpackage;

import android.animation.ValueAnimator;
public final class zp8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cq8 b;

    public zp8(cq8 cq8Var, byte b) {
        this.a = b;
        this.b = cq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cq8 cq8Var = this.b;
        switch (b) {
            case 0:
                cq8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cq8Var.c(true);
                return;
            default:
                cq8Var.getClass();
                cq8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cq8Var.c(true);
                return;
        }
    }
}
