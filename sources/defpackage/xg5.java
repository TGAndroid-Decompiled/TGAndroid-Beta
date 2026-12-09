package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yf5 b;
    public final zg5 c;

    public xg5(zg5 zg5Var, yf5 yf5Var, byte b) {
        this.a = b;
        this.c = zg5Var;
        this.b = yf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        zg5 zg5Var = this.c;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                zg5Var.O0 = null;
                yf5Var.F = false;
                yf5 yf5Var2 = zg5Var.F;
                if (yf5Var2 != null) {
                    if (yf5Var2.getParent() != null) {
                        zg5Var.removeView(zg5Var.F);
                        zg5Var.F.e();
                    }
                    zg5Var.F = null;
                    return;
                }
                return;
            case 1:
                zg5Var.y.e();
                zg5Var.r = null;
                yf5Var.r = false;
                if (!zg5Var.b) {
                    zg5Var.d();
                    zg5Var.E = null;
                    zg5Var.d = 0L;
                }
                if (zg5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                zg5Var.c = f;
                zg5Var.j();
                zg5Var.g(false);
                if (!zg5Var.b) {
                    zg5Var.l0.setVisibility(8);
                    zg5Var.m0.setVisibility(8);
                    zg5Var.f0.setVisibility(8);
                    zg5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (yf5Var.getParent() != null) {
                    zg5Var.removeView(yf5Var);
                    yf5Var.e();
                    return;
                }
                return;
            default:
                if (yf5Var.getParent() != null) {
                    zg5Var.removeView(yf5Var);
                    yf5Var.e();
                    return;
                }
                return;
        }
    }
}
