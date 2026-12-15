package defpackage;

import android.animation.ValueAnimator;
public final class yg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ch5 b;

    public yg5(ch5 ch5Var, byte b) {
        this.a = b;
        this.b = ch5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ch5 ch5Var = this.b;
        switch (b) {
            case 0:
                ch5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ch5Var.i();
                ah5 ah5Var = ch5Var.a;
                if (ah5Var.getParent() != null) {
                    ch5Var.n.updateViewLayout(ah5Var, ch5Var.s);
                    return;
                }
                return;
            default:
                ch5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah5 ah5Var2 = ch5Var.a;
                if (ah5Var2.getParent() != null) {
                    ch5Var.n.updateViewLayout(ah5Var2, ch5Var.s);
                    return;
                }
                return;
        }
    }
}
