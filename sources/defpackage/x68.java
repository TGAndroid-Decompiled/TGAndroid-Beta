package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x68 extends AnimatorListenerAdapter {
    public final byte a;
    public final hf9 b;

    public x68(hf9 hf9Var, byte b) {
        this.a = b;
        this.b = hf9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hf9 hf9Var = this.b;
        switch (b) {
            case 0:
                bm.F2(hf9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                hf9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                hf9Var.R = null;
                hf9Var.o0 = 0.0f;
                hf9Var.m0 = null;
                hf9Var.invalidate();
                return;
        }
    }
}
