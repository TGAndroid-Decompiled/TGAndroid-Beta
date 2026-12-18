package defpackage;

import android.animation.ValueAnimator;
public final class wz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d01 b;

    public wz0(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d01Var.invalidate();
                return;
            case 1:
                d01Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                d01Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d01Var.invalidate();
                return;
        }
    }
}
