package defpackage;

import android.animation.ValueAnimator;
public final class vw8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ax8 b;

    public vw8(ax8 ax8Var, byte b) {
        this.a = b;
        this.b = ax8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ax8 ax8Var = this.b;
        switch (b) {
            case 0:
                ax8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ax8Var.invalidate();
                return;
            case 1:
                ax8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = ax8Var.J + bm.M(28.0f);
                float M2 = ax8Var.K + bm.M(52.0f);
                float f = ax8Var.E;
                ax8Var.H = M - (M * f);
                ax8Var.I = M2 - (f * M2);
                ax8Var.invalidate();
                return;
            case 2:
                ax8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                yw8 yw8Var = ax8Var.c;
                yw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M3 * ax8Var.F));
                yw8Var.requestLayout();
                return;
            default:
                ax8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ax8Var.e();
                return;
        }
    }
}
