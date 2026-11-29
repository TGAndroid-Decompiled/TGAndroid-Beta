package defpackage;

import android.animation.ValueAnimator;
public final class yb5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ec5 b;

    public yb5(ec5 ec5Var, byte b) {
        this.a = b;
        this.b = ec5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ec5 ec5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ec5Var.a0 = floatValue;
                ec5Var.b0.setAlpha(floatValue);
                ec5Var.a.invalidate();
                return;
            default:
                ac5 ac5Var = ec5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ec5Var.I0) {
                    ec5Var.x0.setAlpha(1.0f);
                    ec5Var.I0 = true;
                    ac5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ec5Var.x0.setRotationY(f);
                ac5Var.d.setRotationY(f);
                return;
        }
    }
}
