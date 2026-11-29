package defpackage;

import android.animation.ValueAnimator;
public final class yz5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t06 b;

    public yz5(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                t06Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
