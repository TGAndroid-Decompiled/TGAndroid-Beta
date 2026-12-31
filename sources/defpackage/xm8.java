package defpackage;

import android.animation.ValueAnimator;
public final class xm8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fn8 b;

    public xm8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                fn8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                fn8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
