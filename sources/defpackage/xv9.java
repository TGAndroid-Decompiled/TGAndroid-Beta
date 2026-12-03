package defpackage;

import android.animation.ValueAnimator;
public final class xv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ow9 b;

    public xv9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ow9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                ow9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ow9Var.f.requestLayout();
                return;
            default:
                ow9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bra braVar = ow9Var.F;
                if (braVar.getTitleTextView() != null) {
                    braVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
