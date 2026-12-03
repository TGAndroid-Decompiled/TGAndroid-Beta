package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class ws1 implements Runnable {
    public final byte a;
    public final cw1 b;

    public ws1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void run() {
        y02 y02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = cw1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    cw1Var.ua.start();
                    return;
                }
                return;
            default:
                if (cw1Var.d3 == this && (y02Var = cw1Var.b1) != null && (frameLayout = cw1Var.c3) != null) {
                    y02Var.j(frameLayout, false, true);
                    return;
                }
                return;
        }
    }
}
