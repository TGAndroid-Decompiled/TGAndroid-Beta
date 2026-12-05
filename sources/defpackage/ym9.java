package defpackage;

import android.animation.ValueAnimator;
public final class ym9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nn9 b;

    public ym9(nn9 nn9Var, byte b) {
        this.a = b;
        this.b = nn9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nn9 nn9Var = this.b;
        switch (b) {
            case 0:
                nn9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nn9Var.A0();
                nn9Var.Q.setTranslationX(pl.W1(nn9Var.J, nn9Var.H[0] - nn9Var.I[0], 0));
                nn9Var.Q.setTranslationY(pl.W1(nn9Var.J, nn9Var.H[1] - nn9Var.I[1], 0));
                nn9Var.P.invalidate();
                return;
            default:
                nn9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nn9Var.c0();
                return;
        }
    }
}
