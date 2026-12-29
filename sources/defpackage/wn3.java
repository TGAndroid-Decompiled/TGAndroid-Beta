package defpackage;

import android.animation.ValueAnimator;
public final class wn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yn3 b;

    public wn3(yn3 yn3Var, byte b) {
        this.a = b;
        this.b = yn3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yn3 yn3Var = this.b;
        switch (b) {
            case 0:
                yn3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn3Var.requestLayout();
                pv2 pv2Var = yn3Var.c;
                if (pv2Var != null) {
                    pv2Var.accept(Float.valueOf(yn3Var.a));
                    return;
                }
                return;
            default:
                yn3Var.getClass();
                yn3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn3Var.requestLayout();
                pv2 pv2Var2 = yn3Var.c;
                if (pv2Var2 != null) {
                    pv2Var2.accept(Float.valueOf(yn3Var.a));
                    return;
                }
                return;
        }
    }
}
