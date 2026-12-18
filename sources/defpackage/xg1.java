package defpackage;

import android.animation.ValueAnimator;
public final class xg1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yg1 b;

    public xg1(yg1 yg1Var, byte b) {
        this.a = b;
        this.b = yg1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yg1 yg1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg1Var.n = floatValue;
                yg1Var.f.setTranslationX(floatValue * cm.M(16.0f));
                yg1Var.d.setAlpha(yg1Var.n);
                return;
            default:
                yg1Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = j6c.t6;
                f6c f6cVar = yg1Var.b;
                int f = lq2.f(yg1Var.I, j6c.u0(i, f6cVar), j6c.u0(j6c.h6, f6cVar));
                yg1Var.e.b(f);
                yg1Var.f.setTextColor(f);
                return;
        }
    }
}
