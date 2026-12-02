package defpackage;

import android.animation.ValueAnimator;
public final class xsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zsc b;

    public xsc(zsc zscVar, byte b) {
        this.a = b;
        this.b = zscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                zscVar.getClass();
                zscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                zscVar.U.c();
                return;
            case 1:
                zscVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zscVar.invalidate();
                zscVar.U.c();
                return;
            case 2:
                zscVar.getClass();
                zscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                zscVar.U.c();
                return;
            case 3:
                zscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                return;
            case 4:
                zscVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                return;
            default:
                zscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                return;
        }
    }
}
