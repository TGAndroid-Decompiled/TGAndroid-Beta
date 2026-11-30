package defpackage;

import android.animation.ValueAnimator;
public final class x68 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m88 b;

    public x68(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                m88Var.r2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m88Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m88Var.d3 = floatValue;
                m88Var.b3.setTransitionProgress(floatValue);
                return;
            default:
                m88Var.D0(valueAnimator);
                return;
        }
    }
}
