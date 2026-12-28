package defpackage;

import android.animation.ValueAnimator;
public final class y46 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t56 b;

    public y46(t56 t56Var, byte b) {
        this.a = b;
        this.b = t56Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t56 t56Var = this.b;
        switch (b) {
            case 0:
                t56Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                t56Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
