package defpackage;

import android.animation.ValueAnimator;
public final class wjf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yjf b;

    public wjf(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.getClass();
                yjfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                yjfVar.a0.c();
                return;
            case 1:
                yjfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yjfVar.invalidate();
                yjfVar.a0.c();
                return;
            case 2:
                yjfVar.getClass();
                yjfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                yjfVar.a0.c();
                return;
            case 3:
                yjfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                return;
            case 4:
                yjfVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                return;
            default:
                yjfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yjfVar.invalidate();
                return;
        }
    }
}
