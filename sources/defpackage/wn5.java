package defpackage;

import android.animation.ValueAnimator;
public final class wn5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zn5 b;

    public wn5(zn5 zn5Var, byte b) {
        this.a = b;
        this.b = zn5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        zn5 zn5Var = this.b;
        switch (b) {
            case 0:
                zn5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn5Var.invalidate();
                return;
            default:
                zn5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn5Var.c = floatValue;
                yl5 yl5Var = zn5Var.n0;
                yl5Var.t3.setAlpha(1.0f - floatValue);
                rk5 rk5Var = yl5Var.G1;
                if (rk5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                rk5Var.setAlpha((1.0f - yl5Var.S3.c) * f);
                yl5Var.u1(yl5Var.r2);
                zn5Var.j();
                return;
        }
    }
}
