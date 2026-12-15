package defpackage;

import android.animation.ValueAnimator;
public final class zg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dh5 b;

    public zg5(dh5 dh5Var, byte b) {
        this.a = b;
        this.b = dh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dh5 dh5Var = this.b;
        switch (b) {
            case 0:
                dh5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh5Var.i();
                bh5 bh5Var = dh5Var.a;
                if (bh5Var.getParent() != null) {
                    dh5Var.n.updateViewLayout(bh5Var, dh5Var.s);
                    return;
                }
                return;
            default:
                dh5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bh5 bh5Var2 = dh5Var.a;
                if (bh5Var2.getParent() != null) {
                    dh5Var.n.updateViewLayout(bh5Var2, dh5Var.s);
                    return;
                }
                return;
        }
    }
}
