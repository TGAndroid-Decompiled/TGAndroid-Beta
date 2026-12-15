package defpackage;

import android.animation.ValueAnimator;
public final class zk5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bl5 b;

    public zk5(bl5 bl5Var, byte b) {
        this.a = b;
        this.b = bl5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        bl5 bl5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bl5Var.x = floatValue;
                bl5Var.e.setTranslationY(floatValue * bm.M(48.0f));
                bl5Var.e.setPadding(0, 0, 0, (int) (bl5Var.x * bm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bl5Var.F = floatValue2;
                bl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, floatValue2));
                bl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, bl5Var.F));
                ss1 ss1Var = bl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, bl5Var.F));
                    bl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, bl5Var.F));
                }
                bl5Var.h.setAlpha(bl5Var.F);
                return;
        }
    }
}
