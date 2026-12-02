package defpackage;

import android.animation.ValueAnimator;
public final class y16 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t26 b;

    public y16(t26 t26Var, byte b) {
        this.a = b;
        this.b = t26Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t26 t26Var = this.b;
        switch (b) {
            case 0:
                t26Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                t26Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
