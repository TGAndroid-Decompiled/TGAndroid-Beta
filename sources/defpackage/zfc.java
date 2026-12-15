package defpackage;

import android.animation.ValueAnimator;
public final class zfc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final dgc c;

    public zfc(dgc dgcVar, int i) {
        this.c = dgcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        dgc dgcVar = this.c;
        dgcVar.O = true;
        dgcVar.n.scrollBy(0, floatValue - this.a);
        dgcVar.O = false;
        this.a = floatValue;
    }
}
