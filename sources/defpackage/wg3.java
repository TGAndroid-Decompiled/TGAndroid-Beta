package defpackage;

import android.animation.ValueAnimator;
public final class wg3 implements Runnable {
    public final byte a;
    public final xg3 b;

    public wg3(xg3 xg3Var, byte b) {
        this.a = b;
        this.b = xg3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                ri3 ri3Var = xg3Var.c0;
                ValueAnimator valueAnimator = ri3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ri3Var.l0 = null;
                return;
            default:
                xg3Var.x = false;
                xg3Var.invalidate();
                return;
        }
    }
}
