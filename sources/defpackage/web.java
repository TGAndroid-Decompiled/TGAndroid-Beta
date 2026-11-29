package defpackage;

import android.animation.ValueAnimator;
public final class web implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zeb b;

    public web(zeb zebVar, byte b) {
        this.a = b;
        this.b = zebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zeb zebVar = this.b;
        switch (b) {
            case 0:
                lfb lfbVar = zebVar.y0;
                lfbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lfbVar.V();
                return;
            default:
                lfb lfbVar2 = zebVar.y0;
                lfbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lfbVar2.V();
                return;
        }
    }
}
