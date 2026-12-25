package defpackage;

import android.animation.ValueAnimator;
public final class z93 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ea3 b;

    public z93(ea3 ea3Var, byte b) {
        this.a = b;
        this.b = ea3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ea3 ea3Var = this.b;
        switch (b) {
            case 0:
                ea3Var.getClass();
                ea3Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ea3Var.a.invalidate();
                return;
        }
    }
}
