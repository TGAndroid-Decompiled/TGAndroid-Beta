package defpackage;

import android.animation.ValueAnimator;
public final class w4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z4a b;

    public w4a(z4a z4aVar, byte b) {
        this.a = b;
        this.b = z4aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                z4aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4aVar.a0.l0.invalidate();
                return;
            case 1:
                z4aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4aVar.a0.l0.invalidate();
                return;
            default:
                z4aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4aVar.a0.l0.invalidate();
                return;
        }
    }
}
