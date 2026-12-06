package defpackage;

import android.animation.ValueAnimator;
public final class z72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t82 b;

    public z72(t82 t82Var, byte b) {
        this.a = b;
        this.b = t82Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t82 t82Var = this.b;
        switch (b) {
            case 0:
                t82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                t82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
