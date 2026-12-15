package defpackage;

import android.animation.ValueAnimator;
public final class xr8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final as8 b;

    public xr8(as8 as8Var, byte b) {
        this.a = b;
        this.b = as8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        as8 as8Var = this.b;
        switch (b) {
            case 0:
                as8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as8Var.c(true);
                return;
            default:
                as8Var.getClass();
                as8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as8Var.c(true);
                return;
        }
    }
}
