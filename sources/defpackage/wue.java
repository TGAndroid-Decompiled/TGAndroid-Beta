package defpackage;

import android.animation.ValueAnimator;
public final class wue implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yue b;

    public wue(yue yueVar, byte b) {
        this.a = b;
        this.b = yueVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yue yueVar = this.b;
        switch (b) {
            case 0:
                yueVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yueVar.k.invalidate();
                if (yueVar.n > 1.0f && yueVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(an.M(12.0f), 0);
                    yueVar.r = ofInt;
                    ofInt.addUpdateListener(new wue(yueVar, (byte) 2));
                    yueVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    yueVar.r.start();
                    return;
                }
                return;
            case 1:
                yueVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yueVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (yueVar.i <= yueVar.o / 2) {
                    intValue = -intValue;
                }
                yueVar.p = intValue;
                yueVar.k.invalidate();
                return;
        }
    }
}
