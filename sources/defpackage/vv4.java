package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class vv4 implements Runnable {
    public final byte a;
    public final zv4 b;

    public vv4(zv4 zv4Var, byte b) {
        this.a = b;
        this.b = zv4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        zv4 zv4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = zv4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = zv4Var.d0) != null && valueAnimator.isRunning())) {
                    zv4Var.j(zv4Var.M);
                    return;
                } else {
                    zv4Var.n();
                    return;
                }
            default:
                zv4Var.l();
                return;
        }
    }
}
