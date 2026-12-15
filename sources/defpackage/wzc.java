package defpackage;

import android.animation.ValueAnimator;
public final class wzc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m1d b;

    public wzc(m1d m1dVar, byte b) {
        this.a = b;
        this.b = m1dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m1d m1dVar = this.b;
        switch (b) {
            case 0:
                m1dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                m1dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m1dVar.c1();
                return;
        }
    }
}
