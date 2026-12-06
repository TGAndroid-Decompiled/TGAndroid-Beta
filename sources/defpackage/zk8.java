package defpackage;

import android.animation.ValueAnimator;
public final class zk8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bl8 b;

    public zk8(bl8 bl8Var, byte b) {
        this.a = b;
        this.b = bl8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bl8 bl8Var = this.b;
        switch (b) {
            case 0:
                bl8Var.getClass();
                bl8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bl8Var.invalidate();
                return;
            default:
                bl8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bl8Var.invalidate();
                return;
        }
    }
}
