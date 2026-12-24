package defpackage;

import android.animation.ValueAnimator;
public final class y25 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cp0 b;

    public y25(cp0 cp0Var, byte b) {
        this.a = b;
        this.b = cp0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cp0 cp0Var = this.b;
        switch (b) {
            case 0:
                ((i35) cp0Var.c).invalidate();
                return;
            default:
                ((i35) cp0Var.c).invalidate();
                return;
        }
    }
}
