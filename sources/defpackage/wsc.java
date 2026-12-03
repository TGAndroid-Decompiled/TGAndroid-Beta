package defpackage;

import android.animation.ValueAnimator;
public final class wsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ysc b;

    public wsc(ysc yscVar, byte b) {
        this.a = b;
        this.b = yscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ysc yscVar = this.b;
        switch (b) {
            case 0:
                yscVar.getClass();
                yscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                yscVar.U.c();
                return;
            case 1:
                yscVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yscVar.invalidate();
                yscVar.U.c();
                return;
            case 2:
                yscVar.getClass();
                yscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                yscVar.U.c();
                return;
            case 3:
                yscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                return;
            case 4:
                yscVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                return;
            default:
                yscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                return;
        }
    }
}
