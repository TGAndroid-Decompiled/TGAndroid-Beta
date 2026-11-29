package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xy7 extends AnimatorListenerAdapter {
    public final byte a;
    public final x69 b;

    public xy7(x69 x69Var, byte b) {
        this.a = b;
        this.b = x69Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x69 x69Var = this.b;
        switch (b) {
            case 0:
                hm.B2(x69Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                x69Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                x69Var.R = null;
                x69Var.o0 = 0.0f;
                x69Var.m0 = null;
                x69Var.invalidate();
                return;
        }
    }
}
