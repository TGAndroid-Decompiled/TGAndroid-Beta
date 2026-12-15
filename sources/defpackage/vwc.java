package defpackage;

import android.animation.ValueAnimator;
public final class vwc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wwc b;

    public vwc(wwc wwcVar, byte b) {
        this.a = b;
        this.b = wwcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wwc wwcVar = this.b;
        switch (b) {
            case 0:
                wwcVar.getClass();
                wwcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwcVar.a(wwcVar.S, wwcVar.T);
                return;
            default:
                wwcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwcVar.invalidate();
                return;
        }
    }
}
