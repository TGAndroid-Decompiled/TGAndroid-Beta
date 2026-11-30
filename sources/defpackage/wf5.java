package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yf5 b;

    public wf5(yf5 yf5Var, byte b) {
        this.a = b;
        this.b = yf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                if (yf5Var.c0 == animator) {
                    yf5Var.c0 = null;
                    yf5Var.b();
                    return;
                }
                return;
            default:
                if (yf5Var.b0 == animator) {
                    yf5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                xf5 xf5Var = this.b.a0;
                if (xf5Var != null) {
                    ((qe8) xf5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
