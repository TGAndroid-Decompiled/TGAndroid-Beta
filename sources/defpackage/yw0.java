package defpackage;

import android.animation.ValueAnimator;
public final class yw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ay0 b;

    public yw0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                ay0Var.S0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ay0Var.i();
                return;
            default:
                ay0Var.F.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
