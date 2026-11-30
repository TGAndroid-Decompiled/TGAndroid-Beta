package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class xr1 implements Runnable {
    public final byte a;
    public final cv1 b;

    public xr1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void run() {
        zz1 zz1Var;
        FrameLayout frameLayout;
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = cv1Var.ta;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    cv1Var.ta.start();
                    return;
                }
                return;
            default:
                if (cv1Var.d3 == this && (zz1Var = cv1Var.b1) != null && (frameLayout = cv1Var.c3) != null) {
                    zz1Var.j(frameLayout, false, true);
                    return;
                }
                return;
        }
    }
}
