package defpackage;

import android.animation.ValueAnimator;
public final class wm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hw1 b;
    public final mm1 c;

    public wm1(hw1 hw1Var, mm1 mm1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = mm1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mm1 mm1Var = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.da = am.M(30.0f) * floatValue;
                hw1Var.O7();
                mm1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.da = am.M(30.0f) * floatValue2;
                hw1Var.O7();
                hw1Var.Q7();
                mm1Var.setAlpha(floatValue2);
                return;
        }
    }
}
