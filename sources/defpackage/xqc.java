package defpackage;

import android.animation.ValueAnimator;
public final class xqc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zqc b;

    public xqc(zqc zqcVar, byte b) {
        this.a = b;
        this.b = zqcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zqc zqcVar = this.b;
        switch (b) {
            case 0:
                zqcVar.getClass();
                zqcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                zqcVar.U.c();
                return;
            case 1:
                zqcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zqcVar.invalidate();
                zqcVar.U.c();
                return;
            case 2:
                zqcVar.getClass();
                zqcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                zqcVar.U.c();
                return;
            case 3:
                zqcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                return;
            case 4:
                zqcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                return;
            default:
                zqcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                return;
        }
    }
}
