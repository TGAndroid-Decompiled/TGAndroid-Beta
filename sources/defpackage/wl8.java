package defpackage;

import android.animation.ValueAnimator;
public final class wl8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yl8 b;

    public wl8(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                yl8Var.getClass();
                yl8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl8Var.invalidate();
                return;
            default:
                yl8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl8Var.invalidate();
                return;
        }
    }
}
