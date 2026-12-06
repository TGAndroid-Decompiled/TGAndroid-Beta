package defpackage;

import android.animation.ValueAnimator;
public final class yi3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xl3 b;

    public yi3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.T4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xl3Var.Z4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xl3Var.X4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
