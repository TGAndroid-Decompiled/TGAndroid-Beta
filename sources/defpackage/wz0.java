package defpackage;

import android.animation.ValueAnimator;
public final class wz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i01 b;

    public wz0(i01 i01Var, byte b) {
        this.a = b;
        this.b = i01Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                i01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz0 zz0Var = i01Var.c;
                if (zz0Var != null) {
                    zz0Var.invalidate();
                    return;
                }
                return;
            case 1:
                i01Var.b0();
                return;
            case 2:
                i01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz0 zz0Var2 = i01Var.c;
                if (zz0Var2 != null) {
                    zz0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                i01Var.b0();
                return;
            case 4:
                i01Var.b0();
                return;
            case 5:
                i01Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                i01Var.s0(i01Var.a0.intValue(), intValue, intValue);
                return;
        }
    }
}
