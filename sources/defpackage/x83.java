package defpackage;

import android.animation.ValueAnimator;
public final class x83 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c93 b;

    public x83(c93 c93Var, byte b) {
        this.a = b;
        this.b = c93Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c93 c93Var = this.b;
        switch (b) {
            case 0:
                c93Var.getClass();
                c93Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                c93Var.a.invalidate();
                return;
        }
    }
}
