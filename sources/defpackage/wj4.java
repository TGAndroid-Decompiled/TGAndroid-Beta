package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ck4 b;

    public wj4(ck4 ck4Var, byte b) {
        this.a = b;
        this.b = ck4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ck4 ck4Var = this.b;
        switch (b) {
            case 0:
                if (ck4Var.D0 == animator) {
                    ck4Var.D0 = null;
                    return;
                }
                return;
            default:
                ck4Var.W = ck4Var.e0;
                ck4Var.d0 = ck4Var.h0;
                ck4Var.a0 = ck4Var.f0;
                ck4Var.b0 = ck4Var.g0;
                ck4Var.e0 = -1;
                ck4Var.f0 = -1;
                ck4Var.g0 = -1;
                ck4Var.h0 = -1;
                return;
        }
    }
}
