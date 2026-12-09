package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final zg5 b;

    public yg5(zg5 zg5Var, byte b) {
        this.a = b;
        this.b = zg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zg5 zg5Var = this.b;
        switch (b) {
            case 0:
                zg5Var.O0 = null;
                zg5Var.E.F = false;
                yf5 yf5Var = zg5Var.F;
                if (yf5Var != null) {
                    if (yf5Var.getParent() != null) {
                        zg5Var.removeView(zg5Var.F);
                        zg5Var.F.e();
                    }
                    zg5Var.F = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                zg5Var.K0 = null;
                zg5Var.J0 = 0.0f;
                zg5Var.invalidate();
                return;
            default:
                zg5Var.C0 = null;
                zg5Var.z0 = 1.0f;
                zg5Var.s0 = 0.0f;
                zg5Var.t0 = 0.0f;
                zg5Var.invalidate();
                return;
        }
    }
}
