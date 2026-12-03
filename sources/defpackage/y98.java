package defpackage;

import android.animation.ValueAnimator;
public final class y98 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ob8 b;

    public y98(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ob8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ob8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ob8Var.n3 = floatValue;
                ob8Var.l3.setTransitionProgress(floatValue);
                return;
            default:
                ob8Var.F0(valueAnimator);
                return;
        }
    }
}
