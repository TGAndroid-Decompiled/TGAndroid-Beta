package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wp5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yp5 b;

    public wp5(yp5 yp5Var, byte b) {
        this.a = b;
        this.b = yp5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yp5 yp5Var = this.b;
        switch (b) {
            case 0:
                if (yp5Var.f0 == animator) {
                    yp5Var.f0 = null;
                    yp5Var.b();
                    return;
                }
                return;
            default:
                if (yp5Var.e0 == animator) {
                    yp5Var.e0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                xp5 xp5Var = this.b.d0;
                if (xp5Var != null) {
                    ((bs8) xp5Var).a.i0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
