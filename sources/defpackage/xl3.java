package defpackage;

import android.animation.ValueAnimator;
public final class xl3 implements Runnable {
    public final byte a;
    public final yl3 b;

    public xl3(yl3 yl3Var, byte b) {
        this.a = b;
        this.b = yl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl3 yl3Var = this.b;
        switch (b) {
            case 0:
                qn3 qn3Var = yl3Var.f0;
                ValueAnimator valueAnimator = qn3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                qn3Var.o0 = null;
                return;
            default:
                yl3Var.x = false;
                yl3Var.invalidate();
                return;
        }
    }
}
