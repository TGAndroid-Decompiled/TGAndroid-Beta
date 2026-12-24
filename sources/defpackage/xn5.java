package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xn5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ym5 b;
    public final zn5 c;

    public xn5(zn5 zn5Var, ym5 ym5Var, byte b) {
        this.a = b;
        this.c = zn5Var;
        this.b = ym5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        zn5 zn5Var = this.c;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                zn5Var.R0 = null;
                ym5Var.I = false;
                ym5 ym5Var2 = zn5Var.I;
                if (ym5Var2 != null) {
                    if (ym5Var2.getParent() != null) {
                        zn5Var.removeView(zn5Var.I);
                        zn5Var.I.e();
                    }
                    zn5Var.I = null;
                    return;
                }
                return;
            case 1:
                zn5Var.y.e();
                zn5Var.r = null;
                ym5Var.r = false;
                if (!zn5Var.b) {
                    zn5Var.d();
                    zn5Var.H = null;
                    zn5Var.d = 0L;
                }
                if (zn5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                zn5Var.c = f;
                zn5Var.j();
                zn5Var.g(false);
                if (!zn5Var.b) {
                    zn5Var.o0.setVisibility(8);
                    zn5Var.p0.setVisibility(8);
                    zn5Var.i0.setVisibility(8);
                    zn5Var.j0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ym5Var.getParent() != null) {
                    zn5Var.removeView(ym5Var);
                    ym5Var.e();
                    return;
                }
                return;
            default:
                if (ym5Var.getParent() != null) {
                    zn5Var.removeView(ym5Var);
                    ym5Var.e();
                    return;
                }
                return;
        }
    }
}
