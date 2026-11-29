package defpackage;

import android.animation.ValueAnimator;
public final class z8c implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final e9c c;

    public z8c(e9c e9cVar, int i) {
        this.c = e9cVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        e9c e9cVar = this.c;
        e9cVar.O = true;
        e9cVar.n.scrollBy(0, floatValue - this.a);
        e9cVar.O = false;
        this.a = floatValue;
    }
}
