package defpackage;

import android.animation.ValueAnimator;
public final class xl3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zl3 b;

    public xl3(zl3 zl3Var, byte b) {
        this.a = b;
        this.b = zl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zl3 zl3Var = this.b;
        switch (b) {
            case 0:
                zl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zl3Var.requestLayout();
                uu2 uu2Var = zl3Var.c;
                if (uu2Var != null) {
                    uu2Var.accept(Float.valueOf(zl3Var.a));
                    return;
                }
                return;
            default:
                zl3Var.getClass();
                zl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zl3Var.requestLayout();
                uu2 uu2Var2 = zl3Var.c;
                if (uu2Var2 != null) {
                    uu2Var2.accept(Float.valueOf(zl3Var.a));
                    return;
                }
                return;
        }
    }
}
