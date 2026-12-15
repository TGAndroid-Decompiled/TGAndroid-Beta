package defpackage;

import android.animation.ValueAnimator;
public final class wm8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ym8 b;

    public wm8(ym8 ym8Var, byte b) {
        this.a = b;
        this.b = ym8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ym8 ym8Var = this.b;
        switch (b) {
            case 0:
                ym8Var.getClass();
                ym8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym8Var.invalidate();
                return;
            default:
                ym8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym8Var.invalidate();
                return;
        }
    }
}
