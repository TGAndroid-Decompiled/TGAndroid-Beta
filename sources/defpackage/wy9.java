package defpackage;

import android.animation.ValueAnimator;
public final class wy9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kz9 b;

    public wy9(kz9 kz9Var, byte b) {
        this.a = b;
        this.b = kz9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kz9 kz9Var = this.b;
        switch (b) {
            case 0:
                kz9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                kz9Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mta mtaVar = kz9Var.I;
                if (mtaVar.getTitleTextView() != null) {
                    mtaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
            case 2:
                kz9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                kz9Var.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz9Var.f.requestLayout();
                return;
        }
    }
}
