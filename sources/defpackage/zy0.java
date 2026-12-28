package defpackage;

import android.animation.ValueAnimator;
public final class zy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bz0 b;

    public zy0(bz0 bz0Var, byte b) {
        this.a = b;
        this.b = bz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        bz0 bz0Var = this.b;
        switch (b) {
            case 0:
                dz0 dz0Var = bz0Var.K;
                dz0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                dz0Var.c0();
                dz0Var.k0(dz0Var.b.getTranslationY());
                bz0Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bz0Var.H = floatValue;
                dz0 dz0Var2 = bz0Var.K;
                dz0Var2.b.setTranslationX(floatValue);
                dz0Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bz0Var.H = floatValue2;
                dz0 dz0Var3 = bz0Var.K;
                dz0Var3.b.setTranslationX(floatValue2);
                dz0Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz0 dz0Var4 = bz0Var.K;
                qd qdVar = dz0Var4.b0;
                if (dz0Var4.q0) {
                    i = (int) (dz0Var4.r0 * floatValue3);
                } else {
                    i = 0;
                }
                qdVar.setAlpha(i);
                return;
            default:
                dz0 dz0Var5 = bz0Var.K;
                uy0 uy0Var = dz0Var5.c;
                if (uy0Var != null) {
                    uy0Var.invalidate();
                }
                dz0Var5.c0();
                return;
        }
    }
}
