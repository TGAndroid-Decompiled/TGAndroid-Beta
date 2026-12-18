package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z94 extends AnimatorListenerAdapter {
    public final byte a;
    public final ca4 b;

    public z94(ca4 ca4Var, byte b) {
        this.a = b;
        this.b = ca4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ca4 ca4Var = this.b;
        switch (b) {
            case 0:
                if (animator == ca4Var.f0) {
                    ca4Var.f0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == ca4Var.g0) {
                    ca4Var.g0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == ca4Var.U) {
                    ca4Var.U = null;
                    ca4Var.T = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == ca4Var.V) {
                    ca4Var.V = null;
                    return;
                }
                return;
            default:
                if (!ca4Var.q0) {
                    cm.E2(ca4Var.M);
                    ca4Var.M = null;
                    return;
                }
                return;
        }
    }
}
