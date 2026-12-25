package defpackage;

import android.animation.ValueAnimator;
public final class we9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ye9 b;

    public we9(ye9 ye9Var, byte b) {
        this.a = b;
        this.b = ye9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ye9 ye9Var = this.b;
        switch (b) {
            case 0:
                ye9Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3 am3Var = ye9Var.H;
                if (am3Var != null) {
                    am3Var.invalidate();
                    return;
                }
                return;
            case 1:
                ye9Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3 am3Var2 = ye9Var.H;
                if (am3Var2 != null) {
                    am3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                ye9Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3 am3Var3 = ye9Var.H;
                if (am3Var3 != null) {
                    am3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                ye9Var.getClass();
                ye9Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                am3 am3Var4 = ye9Var.H;
                if (am3Var4 != null) {
                    am3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                ye9Var.getClass();
                ye9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ye9Var.F = true;
                am3 am3Var5 = ye9Var.H;
                if (am3Var5 != null) {
                    am3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                ye9Var.getClass();
                ye9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ye9Var.F = false;
                am3 am3Var6 = ye9Var.H;
                if (am3Var6 != null) {
                    am3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                ye9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3 am3Var7 = ye9Var.H;
                if (am3Var7 != null) {
                    am3Var7.invalidate();
                }
                ro0 ro0Var = ye9Var.I;
                if (ro0Var != null) {
                    ro0Var.invalidate();
                    return;
                }
                return;
            default:
                ye9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3 am3Var8 = ye9Var.H;
                if (am3Var8 != null) {
                    am3Var8.invalidate();
                }
                ro0 ro0Var2 = ye9Var.I;
                if (ro0Var2 != null) {
                    ro0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
