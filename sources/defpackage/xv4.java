package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class xv4 implements Runnable {
    public final byte a;
    public final bw4 b;

    public xv4(bw4 bw4Var, byte b) {
        this.a = b;
        this.b = bw4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        bw4 bw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = bw4Var.d0) != null && valueAnimator.isRunning())) {
                    bw4Var.j(bw4Var.M);
                    return;
                } else {
                    bw4Var.n();
                    return;
                }
            default:
                bw4Var.l();
                return;
        }
    }
}
