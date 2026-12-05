package defpackage;

import android.animation.ValueAnimator;
public final class w49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z49 b;

    public w49(z49 z49Var, byte b) {
        this.a = b;
        this.b = z49Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z49 z49Var = this.b;
        switch (b) {
            case 0:
                z49Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var = z49Var.H;
                if (mh3Var != null) {
                    mh3Var.invalidate();
                    return;
                }
                return;
            case 1:
                z49Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var2 = z49Var.H;
                if (mh3Var2 != null) {
                    mh3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                z49Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var3 = z49Var.H;
                if (mh3Var3 != null) {
                    mh3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                z49Var.getClass();
                z49Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                mh3 mh3Var4 = z49Var.H;
                if (mh3Var4 != null) {
                    mh3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                z49Var.getClass();
                z49Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z49Var.F = true;
                mh3 mh3Var5 = z49Var.H;
                if (mh3Var5 != null) {
                    mh3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                z49Var.getClass();
                z49Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z49Var.F = false;
                mh3 mh3Var6 = z49Var.H;
                if (mh3Var6 != null) {
                    mh3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                z49Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var7 = z49Var.H;
                if (mh3Var7 != null) {
                    mh3Var7.invalidate();
                }
                qm0 qm0Var = z49Var.I;
                if (qm0Var != null) {
                    qm0Var.invalidate();
                    return;
                }
                return;
            default:
                z49Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var8 = z49Var.H;
                if (mh3Var8 != null) {
                    mh3Var8.invalidate();
                }
                qm0 qm0Var2 = z49Var.I;
                if (qm0Var2 != null) {
                    qm0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
