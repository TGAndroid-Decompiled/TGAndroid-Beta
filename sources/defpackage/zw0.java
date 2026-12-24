package defpackage;

import android.animation.ValueAnimator;
public final class zw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final by0 b;

    public zw0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                by0Var.S0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                by0Var.i();
                return;
            default:
                by0Var.F.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
