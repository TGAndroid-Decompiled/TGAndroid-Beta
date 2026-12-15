package defpackage;

import android.animation.ValueAnimator;
public final class wg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ah5 b;

    public wg5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 0:
                ah5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah5Var.i();
                yg5 yg5Var = ah5Var.a;
                if (yg5Var.getParent() != null) {
                    ah5Var.n.updateViewLayout(yg5Var, ah5Var.s);
                    return;
                }
                return;
            default:
                ah5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg5 yg5Var2 = ah5Var.a;
                if (yg5Var2.getParent() != null) {
                    ah5Var.n.updateViewLayout(yg5Var2, ah5Var.s);
                    return;
                }
                return;
        }
    }
}
