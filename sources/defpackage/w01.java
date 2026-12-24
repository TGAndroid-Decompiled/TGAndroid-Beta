package defpackage;

import android.animation.ValueAnimator;
public final class w01 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d11 b;

    public w01(d11 d11Var, byte b) {
        this.a = b;
        this.b = d11Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d11 d11Var = this.b;
        switch (b) {
            case 0:
                d11Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d11Var.invalidate();
                return;
            case 1:
                d11Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                d11Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d11Var.invalidate();
                return;
        }
    }
}
