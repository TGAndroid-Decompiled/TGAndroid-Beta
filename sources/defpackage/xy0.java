package defpackage;

import android.animation.ValueAnimator;
public final class xy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jz0 b;

    public xy0(jz0 jz0Var, byte b) {
        this.a = b;
        this.b = jz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                jz0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az0 az0Var = jz0Var.c;
                if (az0Var != null) {
                    az0Var.invalidate();
                    return;
                }
                return;
            case 1:
                jz0Var.a0();
                return;
            case 2:
                jz0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az0 az0Var2 = jz0Var.c;
                if (az0Var2 != null) {
                    az0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                jz0Var.a0();
                return;
            case 4:
                jz0Var.a0();
                return;
            case 5:
                jz0Var.a0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jz0Var.r0(jz0Var.a0.intValue(), intValue, intValue);
                return;
        }
    }
}
