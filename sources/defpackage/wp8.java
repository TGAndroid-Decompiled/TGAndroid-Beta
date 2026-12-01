package defpackage;

import android.animation.ValueAnimator;
public final class wp8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final aq8 b;

    public wp8(aq8 aq8Var, byte b) {
        this.a = b;
        this.b = aq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        aq8 aq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aq8Var.E2.getLayoutParams().height = gl.V1(floatValue, aq8Var.F2[0].getHeight(), aq8Var.F2[1].getHeight());
                aq8Var.E2.requestLayout();
                return;
            default:
                aq8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aq8Var.c.invalidate();
                return;
        }
    }
}
