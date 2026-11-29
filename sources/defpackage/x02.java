package defpackage;

import android.animation.ValueAnimator;
public final class x02 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o22 b;

    public x02(o22 o22Var, byte b) {
        this.a = b;
        this.b = o22Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o22 o22Var = this.b;
        switch (b) {
            case 0:
                o22Var.M1();
                return;
            case 1:
                o22Var.A2.invalidate();
                return;
            case 2:
                g22 g22Var = o22Var.v2;
                i52 i52Var = o22Var.q2;
                if (g22Var == i52Var && i52Var != null) {
                    i52Var.invalidate();
                    return;
                }
                return;
            case 3:
                o22Var.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dy0 dy0Var = o22Var.c;
                if (dy0Var != null) {
                    dy0Var.invalidate();
                    return;
                }
                return;
            case 4:
                o22Var.v1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                o22Var.M1();
                return;
        }
    }
}
