package defpackage;

import android.animation.ValueAnimator;
public final class wh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final di4 b;

    public wh4(di4 di4Var, byte b) {
        this.a = b;
        this.b = di4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        di4 di4Var = this.b;
        switch (b) {
            case 0:
                di4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                di4Var.invalidate();
                return;
            default:
                di4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                di4Var.invalidate();
                return;
        }
    }
}
