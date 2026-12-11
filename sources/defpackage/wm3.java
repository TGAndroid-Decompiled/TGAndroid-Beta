package defpackage;

import android.animation.ValueAnimator;
public final class wm3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ym3 b;

    public wm3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                ym3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym3Var.requestLayout();
                tv2 tv2Var = ym3Var.c;
                if (tv2Var != null) {
                    tv2Var.accept(Float.valueOf(ym3Var.a));
                    return;
                }
                return;
            default:
                ym3Var.getClass();
                ym3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym3Var.requestLayout();
                tv2 tv2Var2 = ym3Var.c;
                if (tv2Var2 != null) {
                    tv2Var2.accept(Float.valueOf(ym3Var.a));
                    return;
                }
                return;
        }
    }
}
