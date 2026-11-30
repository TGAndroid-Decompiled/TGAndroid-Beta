package defpackage;

import android.animation.ValueAnimator;
public final class yj9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nk9 b;

    public yj9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                nk9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nk9Var.z0();
                nk9Var.Q.setTranslationX(hl.V1(nk9Var.J, nk9Var.H[0] - nk9Var.I[0], 0));
                nk9Var.Q.setTranslationY(hl.V1(nk9Var.J, nk9Var.H[1] - nk9Var.I[1], 0));
                nk9Var.P.invalidate();
                return;
            default:
                nk9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nk9Var.b0();
                return;
        }
    }
}
