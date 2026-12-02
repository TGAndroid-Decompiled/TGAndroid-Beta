package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z51 extends AnimatorListenerAdapter {
    public final byte a;
    public final a61 b;

    public z51(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a61 a61Var = this.b;
        switch (b) {
            case 0:
                a61Var.N = false;
                a61Var.e.t(null, false, true);
                return;
            default:
                a61Var.U = 1.0f;
                a61Var.invalidate();
                return;
        }
    }
}
