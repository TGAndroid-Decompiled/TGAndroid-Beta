package defpackage;

import android.animation.ValueAnimator;
public final class zg3 implements Runnable {
    public final byte a;
    public final ah3 b;

    public zg3(ah3 ah3Var, byte b) {
        this.a = b;
        this.b = ah3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ah3 ah3Var = this.b;
        switch (b) {
            case 0:
                ui3 ui3Var = ah3Var.c0;
                ValueAnimator valueAnimator = ui3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ui3Var.l0 = null;
                return;
            default:
                ah3Var.x = false;
                ah3Var.invalidate();
                return;
        }
    }
}
