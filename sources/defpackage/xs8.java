package defpackage;

import android.animation.ValueAnimator;
public final class xs8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bt8 b;

    public xs8(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bt8 bt8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bt8Var.E2.getLayoutParams().height = am.X1(floatValue, bt8Var.F2[0].getHeight(), bt8Var.F2[1].getHeight());
                bt8Var.E2.requestLayout();
                return;
            default:
                bt8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bt8Var.c.invalidate();
                return;
        }
    }
}
