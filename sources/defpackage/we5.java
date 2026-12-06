package defpackage;

import android.animation.ValueAnimator;
public final class we5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final af5 b;

    public we5(af5 af5Var, byte b) {
        this.a = b;
        this.b = af5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        af5 af5Var = this.b;
        switch (b) {
            case 0:
                af5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af5Var.i();
                ye5 ye5Var = af5Var.a;
                if (ye5Var.getParent() != null) {
                    af5Var.n.updateViewLayout(ye5Var, af5Var.s);
                    return;
                }
                return;
            default:
                af5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ye5 ye5Var2 = af5Var.a;
                if (ye5Var2.getParent() != null) {
                    af5Var.n.updateViewLayout(ye5Var2, af5Var.s);
                    return;
                }
                return;
        }
    }
}
