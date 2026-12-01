package defpackage;

import android.animation.ValueAnimator;
public final class wf0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zf0 b;

    public wf0(zf0 zf0Var, byte b) {
        this.a = b;
        this.b = zf0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zf0 zf0Var = this.b;
        switch (b) {
            case 0:
                zf0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0Var.I = true;
                zf0Var.invalidate();
                return;
            case 1:
                zf0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0Var.I = true;
                zf0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0Var.w0 = floatValue;
                zf0Var.u0.setAlpha(floatValue);
                zf0Var.invalidate();
                return;
        }
    }
}
