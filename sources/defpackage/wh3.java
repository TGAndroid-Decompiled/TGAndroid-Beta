package defpackage;

import android.animation.ValueAnimator;
public final class wh3 implements Runnable {
    public final byte a;
    public final xh3 b;

    public wh3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xh3 xh3Var = this.b;
        switch (b) {
            case 0:
                pj3 pj3Var = xh3Var.c0;
                ValueAnimator valueAnimator = pj3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                pj3Var.l0 = null;
                return;
            default:
                xh3Var.x = false;
                xh3Var.invalidate();
                return;
        }
    }
}
