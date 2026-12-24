package defpackage;

import android.animation.ValueAnimator;
public final class zic implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final djc c;

    public zic(djc djcVar, int i) {
        this.c = djcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        djc djcVar = this.c;
        djcVar.O = true;
        djcVar.n.scrollBy(0, floatValue - this.a);
        djcVar.O = false;
        this.a = floatValue;
    }
}
