package defpackage;

import android.animation.ValueAnimator;
public final class zxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ozc b;

    public zxc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                ozcVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ozcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ozcVar.b1();
                return;
        }
    }
}
