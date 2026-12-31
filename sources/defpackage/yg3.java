package defpackage;

import android.animation.ValueAnimator;
public final class yg3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hh3 b;

    public yg3(hh3 hh3Var, byte b) {
        this.a = b;
        this.b = hh3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hh3 hh3Var = this.b;
        switch (b) {
            case 0:
                hh3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3Var.invalidate();
                return;
            case 1:
                hh3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3Var.invalidate();
                return;
            default:
                hh3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3Var.invalidate();
                return;
        }
    }
}
