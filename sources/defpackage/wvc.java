package defpackage;

import android.animation.ValueAnimator;
public final class wvc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yvc b;

    public wvc(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yvcVar.k.invalidate();
                if (yvcVar.n > 1.0f && yvcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(pl.M(12.0f), 0);
                    yvcVar.r = ofInt;
                    ofInt.addUpdateListener(new wvc(yvcVar, (byte) 2));
                    yvcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    yvcVar.r.start();
                    return;
                }
                return;
            case 1:
                yvcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yvcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (yvcVar.i <= yvcVar.o / 2) {
                    intValue = -intValue;
                }
                yvcVar.p = intValue;
                yvcVar.k.invalidate();
                return;
        }
    }
}
