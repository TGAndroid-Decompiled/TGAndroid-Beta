package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zj3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final yk3 c;

    public zj3(yk3 yk3Var, float f, byte b) {
        this.a = b;
        this.c = yk3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        yk3 yk3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                yk3Var.x3 = null;
                yk3Var.P = false;
                yk3Var.R = true;
                yk3Var.S = true;
                yk3Var.fragmentView.invalidate();
                if (!yk3Var.L) {
                    i = 0;
                }
                yk3Var.A3 = -(gl.M(i + 48) - f);
                yk3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    xk3[] xk3VarArr = yk3Var.f0;
                    if (i2 < xk3VarArr.length) {
                        xk3 xk3Var = xk3VarArr[i2];
                        if (xk3Var != null) {
                            xk3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        yk3Var.fragmentView.requestLayout();
                        lk3 lk3Var = yk3Var.Y;
                        if (lk3Var != null && yk3Var.b.f) {
                            lk3Var.r.requestFocus();
                            gl.F3(yk3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                yk3Var.x3 = null;
                yk3Var.Q = 0;
                yk3Var.P = true;
                if (!yk3Var.L) {
                    i = 0;
                }
                yk3Var.A3 = gl.M(i + 48) - f;
                yk3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    xk3[] xk3VarArr2 = yk3Var.f0;
                    if (i3 < xk3VarArr2.length) {
                        xk3 xk3Var2 = xk3VarArr2[i3];
                        if (xk3Var2 != null) {
                            xk3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        yk3Var.F0.l(false, 1.0f);
                        yk3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
