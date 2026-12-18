package defpackage;

import android.animation.ValueAnimator;
public final class wp5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yp5 b;

    public wp5(yp5 yp5Var, byte b) {
        this.a = b;
        this.b = yp5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        hx1 hx1Var;
        ev evVar;
        byte b = this.a;
        yp5 yp5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yp5Var.x = floatValue;
                yp5Var.e.setTranslationY(floatValue * cm.M(48.0f));
                yp5Var.e.setPadding(0, 0, 0, (int) (yp5Var.x * cm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yp5Var.I = floatValue2;
                yp5Var.n.setScaleX(cm.U1(0.95f, 1.0f, floatValue2));
                yp5Var.n.setScaleY(cm.U1(0.95f, 1.0f, yp5Var.I));
                kt1 kt1Var = yp5Var.f;
                if (kt1Var != null && (hx1Var = kt1Var.a) != null && (evVar = hx1Var.d4) != null) {
                    evVar.setScaleX(cm.U1(1.0f, 0.95f, yp5Var.I));
                    yp5Var.f.a.d4.setScaleY(cm.U1(1.0f, 0.95f, yp5Var.I));
                }
                yp5Var.h.setAlpha(yp5Var.I);
                return;
        }
    }
}
