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
                zqcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zqcVar.k.invalidate();
                if (zqcVar.n > 1.0f && zqcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(gl.M(12.0f), 0);
                    zqcVar.r = ofInt;
                    ofInt.addUpdateListener(new xqc(zqcVar, (byte) 2));
                    zqcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    zqcVar.r.start();
                    return;
                }
                return;
            case 1:
                zqcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (zqcVar.i <= zqcVar.o / 2) {
                    intValue = -intValue;
                }
                zqcVar.p = intValue;
                zqcVar.k.invalidate();
                return;
        }
    }
}
