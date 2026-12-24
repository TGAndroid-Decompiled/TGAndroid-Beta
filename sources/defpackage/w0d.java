package defpackage;

import android.animation.ValueAnimator;
public final class w0d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z0d b;

    public w0d(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                z0dVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z0dVar.invalidate();
                return;
            case 1:
                z0dVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                z0dVar.invalidate();
                return;
            case 2:
                z0dVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                z0dVar.invalidate();
                return;
            default:
                z0dVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                z0dVar.invalidate();
                return;
        }
    }
}
