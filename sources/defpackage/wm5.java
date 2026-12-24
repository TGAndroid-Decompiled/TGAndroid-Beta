package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ym5 b;

    public wm5(ym5 ym5Var, byte b) {
        this.a = b;
        this.b = ym5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                ym5Var.I = false;
                ym5Var.invalidate();
                return;
            case 1:
                xm5 xm5Var = ym5Var.e0;
                if (!ym5Var.c0) {
                    f = 1.0f;
                }
                ym5Var.d0 = f;
                xm5Var.setAlpha(f);
                if (ym5Var.c0) {
                    i = 8;
                }
                xm5Var.setVisibility(i);
                ym5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                ym5Var.K0 = null;
                um5 um5Var = ym5Var.a;
                um5Var.setRotationY(0.0f);
                if (!ym5Var.L0) {
                    um5Var.d.a();
                    return;
                }
                return;
            case 3:
                ym5Var.I = false;
                return;
            default:
                ym5Var.I = false;
                return;
        }
    }
}
