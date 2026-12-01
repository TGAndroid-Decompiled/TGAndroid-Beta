package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class yb2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final cc2 c;
    public final View d;

    public yb2(cc2 cc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = cc2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        cc2 cc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1 ov1Var = cc2Var.F;
                pq0 pq0Var = (pq0) view;
                float measuredHeight = ((((cc2Var.G.getMeasuredHeight() - ov1Var.R9) - ov1Var.ab) / 2.0f) - (pq0Var.getMeasuredHeight() / 2.0f)) + ov1Var.R9;
                if (pq0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - pq0Var.getTop();
                }
                pq0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1 ov1Var2 = cc2Var.F;
                jgc jgcVar = (jgc) view;
                float measuredHeight2 = ((((cc2Var.G.getMeasuredHeight() - ov1Var2.R9) - ov1Var2.ab) / 2.0f) - (jgcVar.getMeasuredHeight() / 2.0f)) + ov1Var2.R9;
                if (jgcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - jgcVar.getTop();
                }
                jgcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
