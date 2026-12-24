package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class xc2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final bd2 c;
    public final View d;

    public xc2(bd2 bd2Var, View view, float f, byte b) {
        this.a = b;
        this.c = bd2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        bd2 bd2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1 zv1Var = bd2Var.F;
                lr0 lr0Var = (lr0) view;
                float measuredHeight = ((((bd2Var.G.getMeasuredHeight() - zv1Var.T9) - zv1Var.fb) / 2.0f) - (lr0Var.getMeasuredHeight() / 2.0f)) + zv1Var.T9;
                if (lr0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - lr0Var.getTop();
                }
                lr0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1 zv1Var2 = bd2Var.F;
                hoc hocVar = (hoc) view;
                float measuredHeight2 = ((((bd2Var.G.getMeasuredHeight() - zv1Var2.T9) - zv1Var2.fb) / 2.0f) - (hocVar.getMeasuredHeight() / 2.0f)) + zv1Var2.T9;
                if (hocVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - hocVar.getTop();
                }
                hocVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
