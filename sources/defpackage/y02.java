package defpackage;

import android.animation.ValueAnimator;
public final class y02 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u22 b;

    public y02(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                u22Var.M1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                u22Var.G();
                u22Var.b.invalidate();
                return;
            case 2:
                u22Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u22Var.F(u22Var.o3.a);
                return;
            case 3:
                u22Var.w1();
                return;
            default:
                u22Var.w1();
                return;
        }
    }
}
