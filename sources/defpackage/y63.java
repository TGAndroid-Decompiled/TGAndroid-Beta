package defpackage;

import android.animation.ValueAnimator;
public final class y63 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d73 b;

    public y63(d73 d73Var, byte b) {
        this.a = b;
        this.b = d73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d73 d73Var = this.b;
        switch (b) {
            case 0:
                d73Var.getClass();
                d73Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                d73Var.a.invalidate();
                return;
        }
    }
}
