package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class wv4 implements Runnable {
    public final byte a;
    public final aw4 b;

    public wv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = aw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = aw4Var.d0) != null && valueAnimator.isRunning())) {
                    aw4Var.j(aw4Var.M);
                    return;
                } else {
                    aw4Var.n();
                    return;
                }
            default:
                aw4Var.l();
                return;
        }
    }
}
