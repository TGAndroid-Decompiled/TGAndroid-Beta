package defpackage;

import android.animation.ValueAnimator;
public final class zz1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s12 b;

    public zz1(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.P1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                s12Var.F();
                s12Var.b.invalidate();
                return;
            case 2:
                s12Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s12Var.E(s12Var.r3.a);
                return;
            case 3:
                s12Var.w1();
                return;
            default:
                s12Var.w1();
                return;
        }
    }
}
