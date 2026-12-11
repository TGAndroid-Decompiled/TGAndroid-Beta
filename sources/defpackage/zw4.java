package defpackage;

import android.animation.ValueAnimator;
public final class zw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ln0 b;

    public zw4(ln0 ln0Var, byte b) {
        this.a = b;
        this.b = ln0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln0 ln0Var = this.b;
        switch (b) {
            case 0:
                ((kx4) ln0Var.c).invalidate();
                return;
            default:
                ((kx4) ln0Var.c).invalidate();
                return;
        }
    }
}
