package defpackage;

import android.animation.ValueAnimator;
public final class wg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zg5 b;

    public wg5(zg5 zg5Var, byte b) {
        this.a = b;
        this.b = zg5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        zg5 zg5Var = this.b;
        switch (b) {
            case 0:
                zg5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg5Var.invalidate();
                return;
            default:
                zg5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg5Var.c = floatValue;
                xe5 xe5Var = zg5Var.k0;
                xe5Var.q3.setAlpha(1.0f - floatValue);
                rd5 rd5Var = xe5Var.D1;
                if (rd5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                rd5Var.setAlpha((1.0f - xe5Var.P3.c) * f);
                xe5Var.t1(xe5Var.o2);
                zg5Var.j();
                return;
        }
    }
}
