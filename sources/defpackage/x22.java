package defpackage;

import android.animation.ValueAnimator;
public final class x22 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t42 b;

    public x22(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                t42Var.P1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                t42Var.F();
                t42Var.b.invalidate();
                return;
            case 2:
                t42Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t42Var.E(t42Var.r3.a);
                return;
            case 3:
                t42Var.w1();
                return;
            default:
                t42Var.w1();
                return;
        }
    }
}
