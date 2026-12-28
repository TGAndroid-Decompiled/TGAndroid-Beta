package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
public final class xv4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final aw4 b;

    public xv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue;
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aw4Var.R = floatValue2;
                aw4Var.d(ro2.f(floatValue2, aw4Var.P[2], aw4Var.Q[2]));
                aw4Var.n.setTextColor(ro2.f(aw4Var.R, aw4Var.P[3], aw4Var.Q[3]));
                int[] iArr = aw4Var.P;
                int f = ro2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = aw4Var.Q;
                int f2 = ro2.f(aw4Var.R, f, ro2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = aw4Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                y69[] y69VarArr = aw4Var.I;
                if (y69VarArr != null) {
                    for (y69 y69Var : y69VarArr) {
                        aje.G1(y69Var.getBackground(), f2, false);
                    }
                }
                aw4Var.invalidate();
                return;
            case 1:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aw4Var.y = floatValue3;
                aw4Var.h.setTranslationY(aw4Var.x + floatValue3);
                aw4Var.n.setTranslationY(floatValue3);
                aw4Var.invalidate();
                return;
            case 2:
                aw4Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aw4Var.invalidate();
                return;
            default:
                aw4Var.c0 = h50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                aw4Var.invalidate();
                return;
        }
    }
}
