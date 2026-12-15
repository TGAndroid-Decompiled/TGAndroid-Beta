package defpackage;

import android.animation.ValueAnimator;
public final class xwc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ywc b;

    public xwc(ywc ywcVar, byte b) {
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
                ywcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.a(ywcVar.S, ywcVar.T);
                return;
            default:
                ywcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.invalidate();
                return;
        }
    }
}
