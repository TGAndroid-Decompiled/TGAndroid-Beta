package defpackage;

import android.animation.ValueAnimator;
public final class w7f implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y7f b;

    public w7f(y7f y7fVar, byte b) {
        this.a = b;
        this.b = y7fVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y7f y7fVar = this.b;
        switch (b) {
            case 0:
                y7fVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7fVar.h();
                y7fVar.g();
                return;
            default:
                y7fVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                y7fVar.h.invalidate();
                return;
        }
    }
}
