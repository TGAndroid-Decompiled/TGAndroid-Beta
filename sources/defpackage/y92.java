package defpackage;

import android.animation.ValueAnimator;
public final class y92 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ta2 b;

    public y92(ta2 ta2Var, byte b) {
        this.a = b;
        this.b = ta2Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ta2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ta2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
