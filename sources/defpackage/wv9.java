package defpackage;

import android.animation.ValueAnimator;
public final class wv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nw9 b;

    public wv9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                nw9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                nw9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nw9Var.f.requestLayout();
                return;
            default:
                nw9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ara araVar = nw9Var.F;
                if (araVar.getTitleTextView() != null) {
                    araVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
