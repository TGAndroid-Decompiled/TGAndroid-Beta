package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final fk4 b;

    public zj4(fk4 fk4Var, byte b) {
        this.a = b;
        this.b = fk4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fk4 fk4Var = this.b;
        switch (b) {
            case 0:
                if (fk4Var.D0 == animator) {
                    fk4Var.D0 = null;
                    return;
                }
                return;
            default:
                fk4Var.W = fk4Var.e0;
                fk4Var.d0 = fk4Var.h0;
                fk4Var.a0 = fk4Var.f0;
                fk4Var.b0 = fk4Var.g0;
                fk4Var.e0 = -1;
                fk4Var.f0 = -1;
                fk4Var.g0 = -1;
                fk4Var.h0 = -1;
                return;
        }
    }
}
