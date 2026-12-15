package defpackage;

import android.animation.ValueAnimator;
public final class ylb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bmb b;

    public ylb(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                nmb nmbVar = bmbVar.j0;
                nmbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmbVar.V();
                return;
            default:
                nmb nmbVar2 = bmbVar.j0;
                nmbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmbVar2.V();
                return;
        }
    }
}
