package defpackage;

import android.animation.ValueAnimator;
public final class x29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z29 b;

    public x29(z29 z29Var, byte b) {
        this.a = b;
        this.b = z29Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z29 z29Var = this.b;
        switch (b) {
            case 0:
                z29Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var = z29Var.H;
                if (tg3Var != null) {
                    tg3Var.invalidate();
                    return;
                }
                return;
            case 1:
                z29Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var2 = z29Var.H;
                if (tg3Var2 != null) {
                    tg3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                z29Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var3 = z29Var.H;
                if (tg3Var3 != null) {
                    tg3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                z29Var.getClass();
                z29Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                tg3 tg3Var4 = z29Var.H;
                if (tg3Var4 != null) {
                    tg3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                z29Var.getClass();
                z29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z29Var.F = true;
                tg3 tg3Var5 = z29Var.H;
                if (tg3Var5 != null) {
                    tg3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                z29Var.getClass();
                z29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z29Var.F = false;
                tg3 tg3Var6 = z29Var.H;
                if (tg3Var6 != null) {
                    tg3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                z29Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var7 = z29Var.H;
                if (tg3Var7 != null) {
                    tg3Var7.invalidate();
                }
                dm0 dm0Var = z29Var.I;
                if (dm0Var != null) {
                    dm0Var.invalidate();
                    return;
                }
                return;
            default:
                z29Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var8 = z29Var.H;
                if (tg3Var8 != null) {
                    tg3Var8.invalidate();
                }
                dm0 dm0Var2 = z29Var.I;
                if (dm0Var2 != null) {
                    dm0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
