package defpackage;

import android.animation.ValueAnimator;
public final class yr9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bs9 b;

    public yr9(bs9 bs9Var, byte b) {
        this.a = b;
        this.b = bs9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bs9 bs9Var = this.b;
        switch (b) {
            case 0:
                bs9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs9Var.g();
                return;
            default:
                bs9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs9Var.g();
                return;
        }
    }
}
