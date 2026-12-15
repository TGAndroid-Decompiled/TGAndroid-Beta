package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final dk4 b;

    public xj4(dk4 dk4Var, byte b) {
        this.a = b;
        this.b = dk4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dk4 dk4Var = this.b;
        switch (b) {
            case 0:
                if (dk4Var.D0 == animator) {
                    dk4Var.D0 = null;
                    return;
                }
                return;
            default:
                dk4Var.W = dk4Var.e0;
                dk4Var.d0 = dk4Var.h0;
                dk4Var.a0 = dk4Var.f0;
                dk4Var.b0 = dk4Var.g0;
                dk4Var.e0 = -1;
                dk4Var.f0 = -1;
                dk4Var.g0 = -1;
                dk4Var.h0 = -1;
                return;
        }
    }
}
