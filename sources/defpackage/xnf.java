package defpackage;

import android.animation.ValueAnimator;
public final class xnf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final aof b;

    public xnf(aof aofVar, byte b) {
        this.a = b;
        this.b = aofVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        aof aofVar = this.b;
        switch (b) {
            case 0:
                aofVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aofVar.invalidate();
                return;
            case 1:
                aofVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                aofVar.invalidate();
                return;
            case 2:
                aofVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                aofVar.invalidate();
                return;
            default:
                aofVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                aofVar.invalidate();
                return;
        }
    }
}
