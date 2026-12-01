package defpackage;

import android.animation.ValueAnimator;
public final class yac implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final cbc c;

    public yac(cbc cbcVar, int i) {
        this.c = cbcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        cbc cbcVar = this.c;
        cbcVar.O = true;
        cbcVar.n.scrollBy(0, floatValue - this.a);
        cbcVar.O = false;
        this.a = floatValue;
    }
}
