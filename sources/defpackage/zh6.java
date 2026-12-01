package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zh6 extends AnimatorListenerAdapter {
    public final byte a;
    public final xk6 b;

    public zh6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                if (xk6Var.d == animator) {
                    xk6Var.d = null;
                    return;
                }
                return;
            default:
                xk6Var.c.setVisibility(8);
                if (xk6Var.d == animator) {
                    xk6Var.d = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.c.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
