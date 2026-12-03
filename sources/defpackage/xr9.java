package defpackage;

import android.animation.ValueAnimator;
public final class xr9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final as9 b;

    public xr9(as9 as9Var, byte b) {
        this.a = b;
        this.b = as9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        as9 as9Var = this.b;
        switch (b) {
            case 0:
                as9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as9Var.g();
                return;
            default:
                as9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as9Var.g();
                return;
        }
    }
}
