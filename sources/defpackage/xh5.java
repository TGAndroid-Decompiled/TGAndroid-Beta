package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yg5 b;
    public final zh5 c;

    public xh5(zh5 zh5Var, yg5 yg5Var, byte b) {
        this.a = b;
        this.c = zh5Var;
        this.b = yg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        zh5 zh5Var = this.c;
        yg5 yg5Var = this.b;
        switch (b) {
            case 0:
                zh5Var.O0 = null;
                yg5Var.F = false;
                yg5 yg5Var2 = zh5Var.F;
                if (yg5Var2 != null) {
                    if (yg5Var2.getParent() != null) {
                        zh5Var.removeView(zh5Var.F);
                        zh5Var.F.e();
                    }
                    zh5Var.F = null;
                    return;
                }
                return;
            case 1:
                zh5Var.y.e();
                zh5Var.r = null;
                yg5Var.r = false;
                if (!zh5Var.b) {
                    zh5Var.d();
                    zh5Var.E = null;
                    zh5Var.d = 0L;
                }
                if (zh5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                zh5Var.c = f;
                zh5Var.j();
                zh5Var.g(false);
                if (!zh5Var.b) {
                    zh5Var.l0.setVisibility(8);
                    zh5Var.m0.setVisibility(8);
                    zh5Var.f0.setVisibility(8);
                    zh5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (yg5Var.getParent() != null) {
                    zh5Var.removeView(yg5Var);
                    yg5Var.e();
                    return;
                }
                return;
            default:
                if (yg5Var.getParent() != null) {
                    zh5Var.removeView(yg5Var);
                    yg5Var.e();
                    return;
                }
                return;
        }
    }
}
