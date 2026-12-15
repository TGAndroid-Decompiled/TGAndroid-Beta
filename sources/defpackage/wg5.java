package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yg5 b;

    public wg5(yg5 yg5Var, byte b) {
        this.a = b;
        this.b = yg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        yg5 yg5Var = this.b;
        switch (b) {
            case 0:
                yg5Var.F = false;
                yg5Var.invalidate();
                return;
            case 1:
                xg5 xg5Var = yg5Var.b0;
                if (!yg5Var.W) {
                    f = 1.0f;
                }
                yg5Var.a0 = f;
                xg5Var.setAlpha(f);
                if (yg5Var.W) {
                    i = 8;
                }
                xg5Var.setVisibility(i);
                yg5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                yg5Var.H0 = null;
                ug5 ug5Var = yg5Var.a;
                ug5Var.setRotationY(0.0f);
                if (!yg5Var.I0) {
                    ug5Var.d.a();
                    return;
                }
                return;
            case 3:
                yg5Var.F = false;
                return;
            default:
                yg5Var.F = false;
                return;
        }
    }
}
