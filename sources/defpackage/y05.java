package defpackage;

import android.animation.ValueAnimator;
public final class y05 implements Runnable {
    public final byte a;
    public final i15 b;

    public y05(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                i15Var.m1 = false;
                return;
            default:
                Object obj = i15.N1;
                if (!i15Var.I && i15Var.I1 > 0) {
                    ValueAnimator valueAnimator = i15Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    i15Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new d64(i15Var, i15Var.I1, new int[1], (byte) 1));
                    i15Var.M1.setDuration(250L);
                    i15Var.M1.setInterpolator(kb.w);
                    i15Var.M1.start();
                    return;
                }
                return;
        }
    }
}
