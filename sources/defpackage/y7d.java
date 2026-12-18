package defpackage;

import android.animation.ValueAnimator;
public final class y7d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b8d b;

    public y7d(b8d b8dVar, byte b) {
        this.a = b;
        this.b = b8dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b8d b8dVar = this.b;
        switch (b) {
            case 0:
                b8dVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b8dVar.invalidate();
                return;
            case 1:
                b8dVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b8dVar.invalidate();
                return;
            case 2:
                b8dVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b8dVar.invalidate();
                return;
            default:
                b8dVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                b8dVar.invalidate();
                return;
        }
    }
}
