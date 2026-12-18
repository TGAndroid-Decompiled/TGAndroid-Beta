package defpackage;

import android.animation.ValueAnimator;
public final class xp3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zp3 b;

    public xp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp3Var.requestLayout();
                lx2 lx2Var = zp3Var.c;
                if (lx2Var != null) {
                    lx2Var.accept(Float.valueOf(zp3Var.a));
                    return;
                }
                return;
            default:
                zp3Var.getClass();
                zp3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp3Var.requestLayout();
                lx2 lx2Var2 = zp3Var.c;
                if (lx2Var2 != null) {
                    lx2Var2.accept(Float.valueOf(zp3Var.a));
                    return;
                }
                return;
        }
    }
}
