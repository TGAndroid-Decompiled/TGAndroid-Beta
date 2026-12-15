package defpackage;

import android.animation.ValueAnimator;
public final class zm8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bn8 b;

    public zm8(bn8 bn8Var, byte b) {
        this.a = b;
        this.b = bn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bn8 bn8Var = this.b;
        switch (b) {
            case 0:
                bn8Var.getClass();
                bn8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn8Var.invalidate();
                return;
            default:
                bn8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn8Var.invalidate();
                return;
        }
    }
}
