package defpackage;

import android.animation.ValueAnimator;
public final class xwc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zwc b;

    public xwc(zwc zwcVar, byte b) {
        this.a = b;
        this.b = zwcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zwc zwcVar = this.b;
        switch (b) {
            case 0:
                zwcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zwcVar.k.invalidate();
                if (zwcVar.n > 1.0f && zwcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    zwcVar.r = ofInt;
                    ofInt.addUpdateListener(new xwc(zwcVar, (byte) 2));
                    zwcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    zwcVar.r.start();
                    return;
                }
                return;
            case 1:
                zwcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zwcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (zwcVar.i <= zwcVar.o / 2) {
                    intValue = -intValue;
                }
                zwcVar.p = intValue;
                zwcVar.k.invalidate();
                return;
        }
    }
}
