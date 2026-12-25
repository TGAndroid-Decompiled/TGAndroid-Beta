package defpackage;

import android.animation.ValueAnimator;
public final class y8d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b9d b;

    public y8d(b9d b9dVar, byte b) {
        this.a = b;
        this.b = b9dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b9d b9dVar = this.b;
        switch (b) {
            case 0:
                b9dVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b9dVar.invalidate();
                return;
            case 1:
                b9dVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b9dVar.invalidate();
                return;
            case 2:
                b9dVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b9dVar.invalidate();
                return;
            default:
                b9dVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b9dVar.invalidate();
                return;
        }
    }
}
