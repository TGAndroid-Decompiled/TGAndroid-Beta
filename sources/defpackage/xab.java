package defpackage;

import android.animation.ValueAnimator;
public final class xab implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final abb b;

    public xab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                abbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abbVar.invalidate();
                return;
            case 1:
                abbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                abbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abbVar.invalidate();
                return;
        }
    }
}
