package defpackage;

import android.animation.ValueAnimator;
public final class zd5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fe5 b;

    public zd5(fe5 fe5Var, byte b) {
        this.a = b;
        this.b = fe5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fe5Var.a0 = floatValue;
                fe5Var.b0.setAlpha(floatValue);
                fe5Var.a.invalidate();
                return;
            default:
                be5 be5Var = fe5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !fe5Var.I0) {
                    fe5Var.x0.setAlpha(1.0f);
                    fe5Var.I0 = true;
                    be5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                fe5Var.x0.setRotationY(f);
                be5Var.d.setRotationY(f);
                return;
        }
    }
}
