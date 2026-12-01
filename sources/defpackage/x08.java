package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x08 extends AnimatorListenerAdapter {
    public final byte a;
    public final y89 b;

    public x08(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                gl.C2(y89Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                y89Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                y89Var.R = null;
                y89Var.o0 = 0.0f;
                y89Var.m0 = null;
                y89Var.invalidate();
                return;
        }
    }
}
