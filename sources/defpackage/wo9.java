package defpackage;

import android.animation.ValueAnimator;
public final class wo9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zo9 b;

    public wo9(zo9 zo9Var, byte b) {
        this.a = b;
        this.b = zo9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                zo9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo9Var.g();
                return;
            default:
                zo9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo9Var.g();
                return;
        }
    }
}
