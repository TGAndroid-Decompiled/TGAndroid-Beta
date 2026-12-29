package defpackage;

import android.animation.ValueAnimator;
public final class x63 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c73 b;

    public x63(c73 c73Var, byte b) {
        this.a = b;
        this.b = c73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c73 c73Var = this.b;
        switch (b) {
            case 0:
                c73Var.getClass();
                c73Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                c73Var.a.invalidate();
                return;
        }
    }
}
