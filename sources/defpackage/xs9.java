package defpackage;

import android.animation.ValueAnimator;
public final class xs9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ot9 b;

    public xs9(ot9 ot9Var, byte b) {
        this.a = b;
        this.b = ot9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ot9 ot9Var = this.b;
        switch (b) {
            case 0:
                ot9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ot9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                ot9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ot9Var.f.requestLayout();
                return;
            default:
                ot9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vna vnaVar = ot9Var.F;
                if (vnaVar.getTitleTextView() != null) {
                    vnaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
