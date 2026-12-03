package defpackage;

import android.animation.ValueAnimator;
public final class x98 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nb8 b;

    public x98(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                nb8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb8Var.n3 = floatValue;
                nb8Var.l3.setTransitionProgress(floatValue);
                return;
            default:
                nb8Var.F0(valueAnimator);
                return;
        }
    }
}
