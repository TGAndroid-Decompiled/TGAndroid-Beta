package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yf5 b;

    public wf5(yf5 yf5Var, byte b) {
        this.a = b;
        this.b = yf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                yf5Var.F = false;
                yf5Var.invalidate();
                return;
            case 1:
                xf5 xf5Var = yf5Var.b0;
                if (!yf5Var.W) {
                    f = 1.0f;
                }
                yf5Var.a0 = f;
                xf5Var.setAlpha(f);
                if (yf5Var.W) {
                    i = 8;
                }
                xf5Var.setVisibility(i);
                yf5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                yf5Var.H0 = null;
                uf5 uf5Var = yf5Var.a;
                uf5Var.setRotationY(0.0f);
                if (!yf5Var.I0) {
                    uf5Var.d.a();
                    return;
                }
                return;
            case 3:
                yf5Var.F = false;
                return;
            default:
                yf5Var.F = false;
                return;
        }
    }
}
