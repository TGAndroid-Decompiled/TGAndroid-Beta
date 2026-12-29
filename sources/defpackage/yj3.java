package defpackage;

import android.animation.ValueAnimator;
public final class yj3 implements Runnable {
    public final byte a;
    public final zj3 b;

    public yj3(zj3 zj3Var, byte b) {
        this.a = b;
        this.b = zj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zj3 zj3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = zj3Var.f0;
                ValueAnimator valueAnimator = rl3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                rl3Var.o0 = null;
                return;
            default:
                zj3Var.x = false;
                zj3Var.invalidate();
                return;
        }
    }
}
