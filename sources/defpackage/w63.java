package defpackage;

import android.animation.ValueAnimator;
public final class w63 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b73 b;

    public w63(b73 b73Var, byte b) {
        this.a = b;
        this.b = b73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b73 b73Var = this.b;
        switch (b) {
            case 0:
                b73Var.getClass();
                b73Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                b73Var.a.invalidate();
                return;
        }
    }
}
