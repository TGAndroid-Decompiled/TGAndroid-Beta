package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y08 extends AnimatorListenerAdapter {
    public final byte a;
    public final a99 b;

    public y08(a99 a99Var, byte b) {
        this.a = b;
        this.b = a99Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a99 a99Var = this.b;
        switch (b) {
            case 0:
                gl.C2(a99Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                a99Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                a99Var.R = null;
                a99Var.o0 = 0.0f;
                a99Var.m0 = null;
                a99Var.invalidate();
                return;
        }
    }
}
