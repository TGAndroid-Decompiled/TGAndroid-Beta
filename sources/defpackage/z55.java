package defpackage;

import android.animation.ValueAnimator;
public final class z55 implements Runnable {
    public final byte a;
    public final j65 b;

    public z55(j65 j65Var, byte b) {
        this.a = b;
        this.b = j65Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j65 j65Var = this.b;
        switch (b) {
            case 0:
                j65Var.p1 = false;
                return;
            default:
                Object obj = j65.Q1;
                if (!j65Var.L && j65Var.L1 > 0) {
                    ValueAnimator valueAnimator = j65Var.P1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    j65Var.P1 = ofFloat;
                    ofFloat.addUpdateListener(new fa4(j65Var, j65Var.L1, new int[1], (byte) 1));
                    j65Var.P1.setDuration(250L);
                    j65Var.P1.setInterpolator(kb.w);
                    j65Var.P1.start();
                    return;
                }
                return;
        }
    }
}
