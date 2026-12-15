package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class yc2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final cd2 c;
    public final View d;

    public yc2(cd2 cd2Var, View view, float f, byte b) {
        this.a = b;
        this.c = cd2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        cd2 cd2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1 gw1Var = cd2Var.F;
                nr0 nr0Var = (nr0) view;
                float measuredHeight = ((((cd2Var.G.getMeasuredHeight() - gw1Var.R9) - gw1Var.db) / 2.0f) - (nr0Var.getMeasuredHeight() / 2.0f)) + gw1Var.R9;
                if (nr0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - nr0Var.getTop();
                }
                nr0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1 gw1Var2 = cd2Var.F;
                mlc mlcVar = (mlc) view;
                float measuredHeight2 = ((((cd2Var.G.getMeasuredHeight() - gw1Var2.R9) - gw1Var2.db) / 2.0f) - (mlcVar.getMeasuredHeight() / 2.0f)) + gw1Var2.R9;
                if (mlcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - mlcVar.getTop();
                }
                mlcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
