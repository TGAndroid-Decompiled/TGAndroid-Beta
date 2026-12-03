package defpackage;

import android.animation.ValueAnimator;
public final class zx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ly0 b;

    public zx0(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                ly0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cy0 cy0Var = ly0Var.c;
                if (cy0Var != null) {
                    cy0Var.invalidate();
                    return;
                }
                return;
            case 1:
                ly0Var.b0();
                return;
            case 2:
                ly0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cy0 cy0Var2 = ly0Var.c;
                if (cy0Var2 != null) {
                    cy0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                ly0Var.b0();
                return;
            case 4:
                ly0Var.b0();
                return;
            case 5:
                ly0Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ly0Var.s0(ly0Var.X.intValue(), intValue, intValue);
                return;
        }
    }
}
