package defpackage;

import android.animation.ValueAnimator;
public final class zm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kw1 b;
    public final pm1 c;

    public zm1(kw1 kw1Var, pm1 pm1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = pm1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pm1 pm1Var = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Z9 = bm.M(30.0f) * floatValue;
                kw1Var.N7();
                pm1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Z9 = bm.M(30.0f) * floatValue2;
                kw1Var.N7();
                kw1Var.P7();
                pm1Var.setAlpha(floatValue2);
                return;
        }
    }
}
