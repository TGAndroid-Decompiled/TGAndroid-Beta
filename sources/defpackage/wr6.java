package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wr6 extends AnimatorListenerAdapter {
    public final byte a;
    public final xu6 b;

    public wr6(xu6 xu6Var, byte b) {
        this.a = b;
        this.b = xu6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xu6 xu6Var = this.b;
        switch (b) {
            case 0:
                if (xu6Var.d == animator) {
                    xu6Var.d = null;
                    return;
                }
                return;
            default:
                xu6Var.c.setVisibility(8);
                if (xu6Var.d == animator) {
                    xu6Var.d = null;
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
