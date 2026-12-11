package defpackage;

import android.animation.ValueAnimator;
public final class wi3 implements Runnable {
    public final byte a;
    public final xi3 b;

    public wi3(xi3 xi3Var, byte b) {
        this.a = b;
        this.b = xi3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi3 xi3Var = this.b;
        switch (b) {
            case 0:
                pk3 pk3Var = xi3Var.c0;
                ValueAnimator valueAnimator = pk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                pk3Var.l0 = null;
                return;
            default:
                xi3Var.x = false;
                xi3Var.invalidate();
                return;
        }
    }
}
