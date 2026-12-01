package defpackage;

import android.animation.ValueAnimator;
public final class zgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final chb b;

    public zgb(chb chbVar, byte b) {
        this.a = b;
        this.b = chbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        chb chbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar = chbVar.y0;
                ohbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.V();
                return;
            default:
                ohb ohbVar2 = chbVar.y0;
                ohbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar2.V();
                return;
        }
    }
}
