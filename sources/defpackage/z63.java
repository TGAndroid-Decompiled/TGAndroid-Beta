package defpackage;

import android.animation.ValueAnimator;
public final class z63 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e73 b;

    public z63(e73 e73Var, byte b) {
        this.a = b;
        this.b = e73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e73 e73Var = this.b;
        switch (b) {
            case 0:
                e73Var.getClass();
                e73Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                e73Var.a.invalidate();
                return;
        }
    }
}
