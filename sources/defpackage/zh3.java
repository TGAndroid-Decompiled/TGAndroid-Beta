package defpackage;

import android.animation.ValueAnimator;
public final class zh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yk3 b;

    public zh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.T4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                yk3Var.Z4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                yk3Var.X4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
