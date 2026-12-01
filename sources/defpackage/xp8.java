package defpackage;

import android.animation.ValueAnimator;
public final class xp8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bq8 b;

    public xp8(bq8 bq8Var, byte b) {
        this.a = b;
        this.b = bq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bq8 bq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bq8Var.E2.getLayoutParams().height = gl.V1(floatValue, bq8Var.F2[0].getHeight(), bq8Var.F2[1].getHeight());
                bq8Var.E2.requestLayout();
                return;
            default:
                bq8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bq8Var.c.invalidate();
                return;
        }
    }
}
