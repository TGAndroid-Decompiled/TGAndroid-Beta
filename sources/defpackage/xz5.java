package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xz5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yz5 b;

    public xz5(yz5 yz5Var, byte b) {
        this.a = b;
        this.b = yz5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yz5 yz5Var = this.b;
        switch (b) {
            case 0:
                yz5Var.e.T1 = null;
                yz5Var.requestLayout();
                return;
            default:
                yz5Var.e.T1 = null;
                yz5Var.a = false;
                return;
        }
    }
}
