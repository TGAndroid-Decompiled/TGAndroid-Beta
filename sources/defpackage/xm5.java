package defpackage;

import android.animation.ValueAnimator;
public final class xm5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bn5 b;

    public xm5(bn5 bn5Var, byte b) {
        this.a = b;
        this.b = bn5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bn5 bn5Var = this.b;
        switch (b) {
            case 0:
                bn5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn5Var.i();
                zm5 zm5Var = bn5Var.a;
                if (zm5Var.getParent() != null) {
                    bn5Var.n.updateViewLayout(zm5Var, bn5Var.s);
                    return;
                }
                return;
            default:
                bn5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm5 zm5Var2 = bn5Var.a;
                if (zm5Var2.getParent() != null) {
                    bn5Var.n.updateViewLayout(zm5Var2, bn5Var.s);
                    return;
                }
                return;
        }
    }
}
