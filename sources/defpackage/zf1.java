package defpackage;

import android.animation.ValueAnimator;
public final class zf1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ag1 b;

    public zf1(ag1 ag1Var, byte b) {
        this.a = b;
        this.b = ag1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ag1 ag1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag1Var.n = floatValue;
                ag1Var.f.setTranslationX(floatValue * am.M(16.0f));
                ag1Var.d.setAlpha(ag1Var.n);
                return;
            default:
                ag1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = jwb.z6;
                ewb ewbVar = ag1Var.b;
                int f = vo2.f(ag1Var.F, jwb.w0(i, ewbVar), jwb.w0(jwb.n6, ewbVar));
                ag1Var.e.b(f);
                ag1Var.f.setTextColor(f);
                return;
        }
    }
}
