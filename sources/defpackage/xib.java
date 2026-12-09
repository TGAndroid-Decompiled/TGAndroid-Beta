package defpackage;

import android.animation.ValueAnimator;
public final class xib implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gkb b;

    public xib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                gkbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                gkbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                gkbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                gkbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                gkbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gkbVar.m();
                gkbVar.r.invalidate();
                gkbVar.n.invalidate();
                return;
        }
    }
}
