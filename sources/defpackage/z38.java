package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class z38 extends AnimatorListenerAdapter {
    public final byte a;
    public final a48 b;

    public z38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.K = null;
                a48Var.f.f(new ub7(this, (byte) 27));
                return;
            default:
                a48Var.f.f(new ub7(this, (byte) 28));
                return;
        }
    }
}
