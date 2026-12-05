package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final zh5 b;

    public xh5(zh5 zh5Var, byte b) {
        this.a = b;
        this.b = zh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zh5 zh5Var = this.b;
        switch (b) {
            case 0:
                if (zh5Var.c0 == animator) {
                    zh5Var.c0 = null;
                    zh5Var.b();
                    return;
                }
                return;
            default:
                if (zh5Var.b0 == animator) {
                    zh5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                yh5 yh5Var = this.b.a0;
                if (yh5Var != null) {
                    ((sh8) yh5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
