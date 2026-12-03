package defpackage;

import android.animation.ValueAnimator;
public final class wbc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final acc c;

    public wbc(acc accVar, int i) {
        this.c = accVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        acc accVar = this.c;
        accVar.O = true;
        accVar.n.scrollBy(0, floatValue - this.a);
        accVar.O = false;
        this.a = floatValue;
    }
}
