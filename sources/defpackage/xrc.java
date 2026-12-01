package defpackage;

import android.animation.ValueAnimator;
public final class xrc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zrc b;

    public xrc(zrc zrcVar, byte b) {
        this.a = b;
        this.b = zrcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zrc zrcVar = this.b;
        switch (b) {
            case 0:
                zrcVar.getClass();
                zrcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zrcVar.invalidate();
                zrcVar.U.c();
                return;
            case 1:
                zrcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zrcVar.invalidate();
                zrcVar.U.c();
                return;
            case 2:
                zrcVar.getClass();
                zrcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zrcVar.invalidate();
                zrcVar.U.c();
                return;
            case 3:
                zrcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zrcVar.invalidate();
                return;
            case 4:
                zrcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zrcVar.invalidate();
                return;
            default:
                zrcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zrcVar.invalidate();
                return;
        }
    }
}
