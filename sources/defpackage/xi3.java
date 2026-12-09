package defpackage;

import android.animation.ValueAnimator;
public final class xi3 implements Runnable {
    public final byte a;
    public final yi3 b;

    public xi3(yi3 yi3Var, byte b) {
        this.a = b;
        this.b = yi3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yi3 yi3Var = this.b;
        switch (b) {
            case 0:
                qk3 qk3Var = yi3Var.c0;
                ValueAnimator valueAnimator = qk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                qk3Var.l0 = null;
                return;
            default:
                yi3Var.x = false;
                yi3Var.invalidate();
                return;
        }
    }
}
