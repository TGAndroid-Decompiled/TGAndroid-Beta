package defpackage;

import android.animation.ValueAnimator;
public final class wpc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final aqc c;

    public wpc(aqc aqcVar, int i) {
        this.c = aqcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        aqc aqcVar = this.c;
        aqcVar.R = true;
        aqcVar.n.scrollBy(0, floatValue - this.a);
        aqcVar.R = false;
        this.a = floatValue;
    }
}
