package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class zr1 implements Runnable {
    public final byte a;
    public final rx1 b;

    public zr1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void run() {
        v22 v22Var;
        FrameLayout frameLayout;
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                if (rx1Var.h3 == this && (v22Var = rx1Var.f1) != null && (frameLayout = rx1Var.g3) != null) {
                    v22Var.j(frameLayout, false, true);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = rx1Var.Ea;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    rx1Var.Ea.start();
                    return;
                }
                return;
        }
    }
}
