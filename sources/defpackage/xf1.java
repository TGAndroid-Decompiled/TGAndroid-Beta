package defpackage;

import android.animation.ValueAnimator;
public final class xf1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yf1 b;

    public xf1(yf1 yf1Var, byte b) {
        this.a = b;
        this.b = yf1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yf1 yf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yf1Var.n = floatValue;
                yf1Var.f.setTranslationX(floatValue * ul.M(16.0f));
                yf1Var.d.setAlpha(yf1Var.n);
                return;
            default:
                yf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = svb.z6;
                nvb nvbVar = yf1Var.b;
                int f = qo2.f(yf1Var.F, svb.w0(i, nvbVar), svb.w0(svb.n6, nvbVar));
                yf1Var.e.b(f);
                yf1Var.f.setTextColor(f);
                return;
        }
    }
}
