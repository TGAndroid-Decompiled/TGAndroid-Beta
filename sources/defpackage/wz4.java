package defpackage;

import android.animation.ValueAnimator;
public final class wz4 implements Runnable {
    public final byte a;
    public final g05 b;

    public wz4(g05 g05Var, byte b) {
        this.a = b;
        this.b = g05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                g05Var.m1 = false;
                return;
            default:
                Object obj = g05.N1;
                if (!g05Var.I && g05Var.I1 > 0) {
                    ValueAnimator valueAnimator = g05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    g05Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new o54(g05Var, g05Var.I1, new int[1], (byte) 1));
                    g05Var.M1.setDuration(250L);
                    g05Var.M1.setInterpolator(jb.w);
                    g05Var.M1.start();
                    return;
                }
                return;
        }
    }
}
