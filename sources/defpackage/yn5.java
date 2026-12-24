package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yn5 extends AnimatorListenerAdapter {
    public final byte a;
    public final zn5 b;

    public yn5(zn5 zn5Var, byte b) {
        this.a = b;
        this.b = zn5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zn5 zn5Var = this.b;
        switch (b) {
            case 0:
                zn5Var.R0 = null;
                zn5Var.H.I = false;
                ym5 ym5Var = zn5Var.I;
                if (ym5Var != null) {
                    if (ym5Var.getParent() != null) {
                        zn5Var.removeView(zn5Var.I);
                        zn5Var.I.e();
                    }
                    zn5Var.I = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                zn5Var.N0 = null;
                zn5Var.M0 = 0.0f;
                zn5Var.invalidate();
                return;
            default:
                zn5Var.F0 = null;
                zn5Var.C0 = 1.0f;
                zn5Var.v0 = 0.0f;
                zn5Var.w0 = 0.0f;
                zn5Var.invalidate();
                return;
        }
    }
}
