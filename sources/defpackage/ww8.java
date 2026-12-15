package defpackage;

import android.animation.ValueAnimator;
public final class ww8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bx8 b;

    public ww8(bx8 bx8Var, byte b) {
        this.a = b;
        this.b = bx8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bx8 bx8Var = this.b;
        switch (b) {
            case 0:
                bx8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bx8Var.invalidate();
                return;
            case 1:
                bx8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = bx8Var.J + bm.M(28.0f);
                float M2 = bx8Var.K + bm.M(52.0f);
                float f = bx8Var.E;
                bx8Var.H = M - (M * f);
                bx8Var.I = M2 - (f * M2);
                bx8Var.invalidate();
                return;
            case 2:
                bx8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                zw8 zw8Var = bx8Var.c;
                zw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M3 * bx8Var.F));
                zw8Var.requestLayout();
                return;
            default:
                bx8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bx8Var.e();
                return;
        }
    }
}
