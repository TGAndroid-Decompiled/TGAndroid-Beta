package defpackage;

import android.animation.ValueAnimator;
public final class xgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ygb b;

    public xgb(ygb ygbVar, byte b) {
        this.a = b;
        this.b = ygbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ygb ygbVar = this.b;
        switch (b) {
            case 0:
                ygbVar.b(valueAnimator);
                return;
            default:
                ygbVar.getClass();
                ygbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
