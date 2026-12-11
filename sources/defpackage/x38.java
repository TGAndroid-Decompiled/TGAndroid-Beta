package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x38 extends AnimatorListenerAdapter {
    public final byte a;
    public final ec9 b;

    public x38(ec9 ec9Var, byte b) {
        this.a = b;
        this.b = ec9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ec9 ec9Var = this.b;
        switch (b) {
            case 0:
                am.E2(ec9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ec9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                ec9Var.R = null;
                ec9Var.o0 = 0.0f;
                ec9Var.m0 = null;
                ec9Var.invalidate();
                return;
        }
    }
}
