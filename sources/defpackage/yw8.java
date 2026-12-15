package defpackage;

import android.animation.ValueAnimator;
public final class yw8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dx8 b;

    public yw8(dx8 dx8Var, byte b) {
        this.a = b;
        this.b = dx8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dx8 dx8Var = this.b;
        switch (b) {
            case 0:
                dx8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dx8Var.invalidate();
                return;
            case 1:
                dx8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = dx8Var.J + bm.M(28.0f);
                float M2 = dx8Var.K + bm.M(52.0f);
                float f = dx8Var.E;
                dx8Var.H = M - (M * f);
                dx8Var.I = M2 - (f * M2);
                dx8Var.invalidate();
                return;
            case 2:
                dx8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                bx8 bx8Var = dx8Var.c;
                bx8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M3 * dx8Var.F));
                bx8Var.requestLayout();
                return;
            default:
                dx8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dx8Var.e();
                return;
        }
    }
}
