package defpackage;

import android.animation.ValueAnimator;
public final class xt8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bu8 b;

    public xt8(bu8 bu8Var, byte b) {
        this.a = b;
        this.b = bu8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bu8 bu8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bu8Var.E2.getLayoutParams().height = bm.X1(floatValue, bu8Var.F2[0].getHeight(), bu8Var.F2[1].getHeight());
                bu8Var.E2.requestLayout();
                return;
            default:
                bu8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bu8Var.c.invalidate();
                return;
        }
    }
}
