package defpackage;

import android.animation.ValueAnimator;
public final class yk9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nl9 b;

    public yk9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                nl9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nl9Var.z0();
                nl9Var.Q.setTranslationX(gl.V1(nl9Var.J, nl9Var.H[0] - nl9Var.I[0], 0));
                nl9Var.Q.setTranslationY(gl.V1(nl9Var.J, nl9Var.H[1] - nl9Var.I[1], 0));
                nl9Var.P.invalidate();
                return;
            default:
                nl9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nl9Var.b0();
                return;
        }
    }
}
