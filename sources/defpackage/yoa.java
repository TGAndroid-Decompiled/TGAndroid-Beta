package defpackage;

import android.animation.ValueAnimator;
public final class yoa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ypa b;
    public final era c;

    public yoa(era eraVar, ypa ypaVar, byte b) {
        this.a = b;
        this.c = eraVar;
        this.b = ypaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ypa ypaVar = this.b;
        era eraVar = this.c;
        switch (b) {
            case 0:
                eraVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ypaVar.h.invalidate();
                return;
            default:
                eraVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ypaVar.h.invalidate();
                return;
        }
    }
}
