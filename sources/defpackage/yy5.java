package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yy5 extends AnimatorListenerAdapter {
    public final byte a;
    public final zy5 b;

    public yy5(zy5 zy5Var, byte b) {
        this.a = b;
        this.b = zy5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zy5 zy5Var = this.b;
        switch (b) {
            case 0:
                zy5Var.e.T1 = null;
                zy5Var.requestLayout();
                return;
            default:
                zy5Var.e.T1 = null;
                zy5Var.a = false;
                return;
        }
    }
}
