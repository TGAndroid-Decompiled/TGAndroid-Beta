package defpackage;

import android.animation.ValueAnimator;
public final class xj4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ek4 b;

    public xj4(ek4 ek4Var, byte b) {
        this.a = b;
        this.b = ek4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ek4 ek4Var = this.b;
        switch (b) {
            case 0:
                ek4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek4Var.invalidate();
                return;
            default:
                ek4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek4Var.invalidate();
                return;
        }
    }
}
