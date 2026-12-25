package defpackage;

import android.animation.ValueAnimator;
public final class vz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h01 b;

    public vz0(h01 h01Var, byte b) {
        this.a = b;
        this.b = h01Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                h01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz0 yz0Var = h01Var.c;
                if (yz0Var != null) {
                    yz0Var.invalidate();
                    return;
                }
                return;
            case 1:
                h01Var.b0();
                return;
            case 2:
                h01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz0 yz0Var2 = h01Var.c;
                if (yz0Var2 != null) {
                    yz0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                h01Var.b0();
                return;
            case 4:
                h01Var.b0();
                return;
            case 5:
                h01Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                h01Var.s0(h01Var.a0.intValue(), intValue, intValue);
                return;
        }
    }
}
