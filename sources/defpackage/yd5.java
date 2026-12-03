package defpackage;

import android.animation.ValueAnimator;
public final class yd5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ee5 b;

    public yd5(ee5 ee5Var, byte b) {
        this.a = b;
        this.b = ee5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ee5Var.a0 = floatValue;
                ee5Var.b0.setAlpha(floatValue);
                ee5Var.a.invalidate();
                return;
            default:
                ae5 ae5Var = ee5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ee5Var.I0) {
                    ee5Var.x0.setAlpha(1.0f);
                    ee5Var.I0 = true;
                    ae5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ee5Var.x0.setRotationY(f);
                ae5Var.d.setRotationY(f);
                return;
        }
    }
}
