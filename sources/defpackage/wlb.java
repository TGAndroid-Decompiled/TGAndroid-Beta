package defpackage;

import android.animation.ValueAnimator;
public final class wlb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zlb b;

    public wlb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                lmb lmbVar = zlbVar.m0;
                lmbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.V();
                return;
            default:
                lmb lmbVar2 = zlbVar.m0;
                lmbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar2.V();
                return;
        }
    }
}
