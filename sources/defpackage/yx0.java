package defpackage;

import android.animation.ValueAnimator;
public final class yx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ky0 b;

    public yx0(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                ky0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                by0 by0Var = ky0Var.c;
                if (by0Var != null) {
                    by0Var.invalidate();
                    return;
                }
                return;
            case 1:
                ky0Var.b0();
                return;
            case 2:
                ky0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                by0 by0Var2 = ky0Var.c;
                if (by0Var2 != null) {
                    by0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                ky0Var.b0();
                return;
            case 4:
                ky0Var.b0();
                return;
            case 5:
                ky0Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ky0Var.s0(ky0Var.X.intValue(), intValue, intValue);
                return;
        }
    }
}
