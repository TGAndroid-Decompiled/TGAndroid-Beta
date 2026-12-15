package defpackage;

import android.animation.ValueAnimator;
public final class wh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zh5 b;

    public wh5(zh5 zh5Var, byte b) {
        this.a = b;
        this.b = zh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        zh5 zh5Var = this.b;
        switch (b) {
            case 0:
                zh5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh5Var.invalidate();
                return;
            default:
                zh5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh5Var.c = floatValue;
                xf5 xf5Var = zh5Var.k0;
                xf5Var.q3.setAlpha(1.0f - floatValue);
                re5 re5Var = xf5Var.D1;
                if (re5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                re5Var.setAlpha((1.0f - xf5Var.P3.c) * f);
                xf5Var.t1(xf5Var.o2);
                zh5Var.j();
                return;
        }
    }
}
