package defpackage;

import android.animation.ValueAnimator;
public final class ww4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fn0 b;

    public ww4(fn0 fn0Var, byte b) {
        this.a = b;
        this.b = fn0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fn0 fn0Var = this.b;
        switch (b) {
            case 0:
                ((hx4) fn0Var.c).invalidate();
                return;
            default:
                ((hx4) fn0Var.c).invalidate();
                return;
        }
    }
}
