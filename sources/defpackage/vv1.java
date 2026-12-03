package defpackage;

import android.animation.ValueAnimator;
public final class vv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nl7 b;

    public vv1(nl7 nl7Var, byte b) {
        this.a = b;
        this.b = nl7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nl7 nl7Var = this.b;
        switch (b) {
            case 0:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
