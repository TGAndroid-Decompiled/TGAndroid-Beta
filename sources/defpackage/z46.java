package defpackage;

import android.animation.ValueAnimator;
public final class z46 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u56 b;

    public z46(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                u56Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                u56Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
