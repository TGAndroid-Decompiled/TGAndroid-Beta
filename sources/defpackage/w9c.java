package defpackage;

import android.animation.ValueAnimator;
public final class w9c implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final aac c;

    public w9c(aac aacVar, int i) {
        this.c = aacVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        aac aacVar = this.c;
        aacVar.O = true;
        aacVar.n.scrollBy(0, floatValue - this.a);
        aacVar.O = false;
        this.a = floatValue;
    }
}
