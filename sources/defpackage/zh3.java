package defpackage;

import android.animation.ValueAnimator;
public final class zh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ji3 b;

    public zh3(ji3 ji3Var, byte b) {
        this.a = b;
        this.b = ji3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ji3 ji3Var = this.b;
        switch (b) {
            case 0:
                ji3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3Var.invalidate();
                return;
            case 1:
                ji3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3Var.invalidate();
                return;
            default:
                ji3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3Var.invalidate();
                return;
        }
    }
}
