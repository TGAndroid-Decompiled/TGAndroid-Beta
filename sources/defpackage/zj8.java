package defpackage;

import android.animation.ValueAnimator;
public final class zj8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ik8 b;

    public zj8(ik8 ik8Var, byte b) {
        this.a = b;
        this.b = ik8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ik8 ik8Var = this.b;
        switch (b) {
            case 0:
                ik8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ik8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
