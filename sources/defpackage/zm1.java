package defpackage;

import android.animation.ValueAnimator;
public final class zm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gw1 b;

    public zm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Uc();
                return;
            case 1:
                gw1Var.gb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.K7();
                return;
            case 2:
                gw1Var.gb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.K7();
                return;
            case 3:
                gw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Uc();
                return;
            default:
                gw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uu1 uu1Var = gw1Var.m1;
                if (uu1Var != null) {
                    uu1Var.invalidate();
                    gw1Var.A0.invalidate();
                    return;
                }
                return;
        }
    }
}
