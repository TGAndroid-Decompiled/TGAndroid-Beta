package defpackage;

import android.animation.ValueAnimator;
public final class wvb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zvb b;

    public wvb(zvb zvbVar, byte b) {
        this.a = b;
        this.b = zvbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zvb zvbVar = this.b;
        switch (b) {
            case 0:
                lwb lwbVar = zvbVar.m0;
                lwbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.V();
                return;
            default:
                lwb lwbVar2 = zvbVar.m0;
                lwbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar2.V();
                return;
        }
    }
}
