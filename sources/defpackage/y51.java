package defpackage;

import android.animation.ValueAnimator;
public final class y51 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a61 b;

    public y51(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a61 a61Var = this.b;
        switch (b) {
            case 0:
                a61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                a61Var.invalidate();
                return;
            case 1:
                a61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.invalidate();
                return;
            case 2:
                a61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.invalidate();
                return;
            case 3:
                a61Var.getClass();
                a61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.invalidate();
                return;
            default:
                a61Var.getClass();
                a61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.invalidate();
                return;
        }
    }
}
