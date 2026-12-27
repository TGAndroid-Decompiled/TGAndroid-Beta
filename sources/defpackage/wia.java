package defpackage;

import android.animation.ValueAnimator;
public final class wia implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zia b;

    public wia(zia ziaVar, byte b) {
        this.a = b;
        this.b = ziaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zia ziaVar = this.b;
        switch (b) {
            case 0:
                ziaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ziaVar.a0.l0.invalidate();
                return;
            case 1:
                ziaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ziaVar.a0.l0.invalidate();
                return;
            default:
                ziaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ziaVar.a0.l0.invalidate();
                return;
        }
    }
}
