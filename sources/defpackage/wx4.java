package defpackage;

import android.animation.ValueAnimator;
public final class wx4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jn0 b;

    public wx4(jn0 jn0Var, byte b) {
        this.a = b;
        this.b = jn0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jn0 jn0Var = this.b;
        switch (b) {
            case 0:
                ((hy4) jn0Var.c).invalidate();
                return;
            default:
                ((hy4) jn0Var.c).invalidate();
                return;
        }
    }
}
