package defpackage;

import android.animation.ValueAnimator;
public final class xc3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fd3 b;

    public xc3(fd3 fd3Var, vc9 vc9Var, byte b) {
        this.a = b;
        this.b = fd3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fd3 fd3Var = this.b;
        switch (b) {
            case 0:
                fd3Var.Q();
                return;
            default:
                fd3Var.M();
                return;
        }
    }
}
