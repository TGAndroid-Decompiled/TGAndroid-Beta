package defpackage;

import android.animation.ValueAnimator;
public final class xbc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final bcc c;

    public xbc(bcc bccVar, int i) {
        this.c = bccVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        bcc bccVar = this.c;
        bccVar.O = true;
        bccVar.n.scrollBy(0, floatValue - this.a);
        bccVar.O = false;
        this.a = floatValue;
    }
}
