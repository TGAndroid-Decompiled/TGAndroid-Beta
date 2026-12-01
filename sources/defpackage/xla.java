package defpackage;

import android.animation.ValueAnimator;
public final class xla implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wma b;
    public final coa c;

    public xla(coa coaVar, wma wmaVar, byte b) {
        this.a = b;
        this.c = coaVar;
        this.b = wmaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wma wmaVar = this.b;
        coa coaVar = this.c;
        switch (b) {
            case 0:
                coaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wmaVar.h.invalidate();
                return;
            default:
                coaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wmaVar.h.invalidate();
                return;
        }
    }
}
