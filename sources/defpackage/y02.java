package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y02 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final i12 c;

    public y02(i12 i12Var, boolean z, byte b) {
        this.a = b;
        this.c = i12Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        i12 i12Var = this.c;
        switch (b) {
            case 0:
                j22 j22Var = i12Var.e;
                if (!z) {
                    j22Var.I2.setVisibility(8);
                    M = 0;
                } else {
                    j22Var.B2.setVisibility(8);
                    M = gl.M(36.0f);
                }
                for (int i = 0; i < j22Var.G1.size(); i++) {
                    ((e32) j22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (i12Var.a == animator) {
                    i12Var.a = null;
                    return;
                }
                return;
            default:
                j22 j22Var2 = i12Var.e;
                j22Var2.F2 = z;
                if (!z) {
                    j22Var2.G2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                j22 j22Var = this.c.e;
                if (this.b) {
                    j22Var.I2.setAlpha(0.0f);
                    j22Var.I2.setVisibility(0);
                    int M = gl.M(36.0f);
                    for (int i = 0; i < j22Var.G1.size(); i++) {
                        ((e32) j22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                j22Var.B2.setAlpha(0.0f);
                j22Var.B2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
