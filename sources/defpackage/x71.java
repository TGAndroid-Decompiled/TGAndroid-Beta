package defpackage;

import android.animation.ValueAnimator;
public final class x71 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z71 b;

    public x71(z71 z71Var, byte b) {
        this.a = b;
        this.b = z71Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z71 z71Var = this.b;
        switch (b) {
            case 0:
                z71Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                z71Var.invalidate();
                return;
            case 1:
                z71Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z71Var.invalidate();
                return;
            case 2:
                z71Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z71Var.invalidate();
                return;
            case 3:
                z71Var.getClass();
                z71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z71Var.invalidate();
                return;
            default:
                z71Var.getClass();
                z71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z71Var.invalidate();
                return;
        }
    }
}
