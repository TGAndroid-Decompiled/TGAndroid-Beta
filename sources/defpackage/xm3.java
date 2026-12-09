package defpackage;

import android.animation.ValueAnimator;
public final class xm3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zm3 b;

    public xm3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm3Var.requestLayout();
                vv2 vv2Var = zm3Var.c;
                if (vv2Var != null) {
                    vv2Var.accept(Float.valueOf(zm3Var.a));
                    return;
                }
                return;
            default:
                zm3Var.getClass();
                zm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm3Var.requestLayout();
                vv2 vv2Var2 = zm3Var.c;
                if (vv2Var2 != null) {
                    vv2Var2.accept(Float.valueOf(zm3Var.a));
                    return;
                }
                return;
        }
    }
}
