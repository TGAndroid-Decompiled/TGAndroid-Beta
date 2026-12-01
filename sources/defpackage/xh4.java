package defpackage;

import android.animation.ValueAnimator;
public final class xh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ei4 b;

    public xh4(ei4 ei4Var, byte b) {
        this.a = b;
        this.b = ei4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ei4 ei4Var = this.b;
        switch (b) {
            case 0:
                ei4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ei4Var.invalidate();
                return;
            default:
                ei4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ei4Var.invalidate();
                return;
        }
    }
}
