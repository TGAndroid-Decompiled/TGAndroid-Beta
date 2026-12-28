package defpackage;

import android.animation.ValueAnimator;
public final class xj3 implements Runnable {
    public final byte a;
    public final yj3 b;

    public xj3(yj3 yj3Var, byte b) {
        this.a = b;
        this.b = yj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yj3 yj3Var = this.b;
        switch (b) {
            case 0:
                ql3 ql3Var = yj3Var.f0;
                ValueAnimator valueAnimator = ql3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ql3Var.o0 = null;
                return;
            default:
                yj3Var.x = false;
                yj3Var.invalidate();
                return;
        }
    }
}
