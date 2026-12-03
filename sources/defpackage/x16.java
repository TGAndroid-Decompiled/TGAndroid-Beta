package defpackage;

import android.animation.ValueAnimator;
public final class x16 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s26 b;

    public x16(s26 s26Var, byte b) {
        this.a = b;
        this.b = s26Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s26 s26Var = this.b;
        switch (b) {
            case 0:
                s26Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                s26Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
