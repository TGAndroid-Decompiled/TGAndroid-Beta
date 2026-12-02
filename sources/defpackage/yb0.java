package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yb0 extends AnimatorListenerAdapter {
    public final byte a;
    public final lc0 b;

    public yb0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lc0Var.f = false;
                return;
            default:
                if (lc0Var.G) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                lc0Var.n0(false, f);
                lc0Var.G = false;
                return;
        }
    }
}
