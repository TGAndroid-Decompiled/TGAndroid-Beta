package defpackage;

import android.animation.ValueAnimator;
public final class x7a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a8a b;

    public x7a(a8a a8aVar, byte b) {
        this.a = b;
        this.b = a8aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a8a a8aVar = this.b;
        switch (b) {
            case 0:
                a8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8aVar.W.i0.invalidate();
                return;
            case 1:
                a8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8aVar.W.i0.invalidate();
                return;
            default:
                a8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8aVar.W.i0.invalidate();
                return;
        }
    }
}
