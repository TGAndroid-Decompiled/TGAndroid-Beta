package defpackage;

import android.animation.ValueAnimator;
public final class zz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b01 b;

    public zz0(b01 b01Var, byte b) {
        this.a = b;
        this.b = b01Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        b01 b01Var = this.b;
        switch (b) {
            case 0:
                d01 d01Var = b01Var.K;
                d01Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                d01Var.b0();
                d01Var.k0(d01Var.b.getTranslationY());
                b01Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b01Var.H = floatValue;
                d01 d01Var2 = b01Var.K;
                d01Var2.b.setTranslationX(floatValue);
                d01Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b01Var.H = floatValue2;
                d01 d01Var3 = b01Var.K;
                d01Var3.b.setTranslationX(floatValue2);
                d01Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d01 d01Var4 = b01Var.K;
                ud udVar = d01Var4.b0;
                if (d01Var4.q0) {
                    i = (int) (d01Var4.r0 * floatValue3);
                } else {
                    i = 0;
                }
                udVar.setAlpha(i);
                return;
            default:
                d01 d01Var5 = b01Var.K;
                uz0 uz0Var = d01Var5.c;
                if (uz0Var != null) {
                    uz0Var.invalidate();
                }
                d01Var5.b0();
                return;
        }
    }
}
