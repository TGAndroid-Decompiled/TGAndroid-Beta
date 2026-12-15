package defpackage;

import android.animation.ValueAnimator;
public final class wj4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dk4 b;

    public wj4(dk4 dk4Var, byte b) {
        this.a = b;
        this.b = dk4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dk4 dk4Var = this.b;
        switch (b) {
            case 0:
                dk4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dk4Var.invalidate();
                return;
            default:
                dk4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dk4Var.invalidate();
                return;
        }
    }
}
