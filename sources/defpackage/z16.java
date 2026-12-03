package defpackage;

import android.animation.ValueAnimator;
public final class z16 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u26 b;

    public z16(u26 u26Var, byte b) {
        this.a = b;
        this.b = u26Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u26 u26Var = this.b;
        switch (b) {
            case 0:
                u26Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                u26Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
