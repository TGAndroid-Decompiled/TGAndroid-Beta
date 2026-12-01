package defpackage;

import android.animation.ValueAnimator;
public final class w29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y29 b;

    public w29(y29 y29Var, byte b) {
        this.a = b;
        this.b = y29Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y29 y29Var = this.b;
        switch (b) {
            case 0:
                y29Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var = y29Var.H;
                if (tg3Var != null) {
                    tg3Var.invalidate();
                    return;
                }
                return;
            case 1:
                y29Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var2 = y29Var.H;
                if (tg3Var2 != null) {
                    tg3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                y29Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var3 = y29Var.H;
                if (tg3Var3 != null) {
                    tg3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                y29Var.getClass();
                y29Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                tg3 tg3Var4 = y29Var.H;
                if (tg3Var4 != null) {
                    tg3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                y29Var.getClass();
                y29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y29Var.F = true;
                tg3 tg3Var5 = y29Var.H;
                if (tg3Var5 != null) {
                    tg3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                y29Var.getClass();
                y29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y29Var.F = false;
                tg3 tg3Var6 = y29Var.H;
                if (tg3Var6 != null) {
                    tg3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                y29Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var7 = y29Var.H;
                if (tg3Var7 != null) {
                    tg3Var7.invalidate();
                }
                dm0 dm0Var = y29Var.I;
                if (dm0Var != null) {
                    dm0Var.invalidate();
                    return;
                }
                return;
            default:
                y29Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var8 = y29Var.H;
                if (tg3Var8 != null) {
                    tg3Var8.invalidate();
                }
                dm0 dm0Var2 = y29Var.I;
                if (dm0Var2 != null) {
                    dm0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
