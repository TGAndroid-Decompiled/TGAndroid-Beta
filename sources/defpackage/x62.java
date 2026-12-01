package defpackage;

import android.animation.ValueAnimator;
public final class x62 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b72 b;

    public x62(b72 b72Var, byte b) {
        this.a = b;
        this.b = b72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b72 b72Var = this.b;
        switch (b) {
            case 0:
                b72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b72Var.invalidate();
                return;
            default:
                b72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b72Var.invalidate();
                return;
        }
    }
}
