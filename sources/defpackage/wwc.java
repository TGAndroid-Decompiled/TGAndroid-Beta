package defpackage;

import android.animation.ValueAnimator;
public final class wwc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ywc b;

    public wwc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                ywcVar.getClass();
                ywcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                ywcVar.U.c();
                return;
            case 1:
                ywcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.invalidate();
                ywcVar.U.c();
                return;
            case 2:
                ywcVar.getClass();
                ywcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                ywcVar.U.c();
                return;
            case 3:
                ywcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                return;
            case 4:
                ywcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                return;
            default:
                ywcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                return;
        }
    }
}
