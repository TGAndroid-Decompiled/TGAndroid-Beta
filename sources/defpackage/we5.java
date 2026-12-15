package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class we5 extends AnimatorListenerAdapter {
    public final byte a;
    public final xf5 b;

    public we5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                xf5Var.K1.setVisibility(4);
                xf5Var.L1.setVisibility(4);
                xf5Var.J1.setVisibility(4);
                return;
            default:
                xf5Var.W1 = null;
                return;
        }
    }
}
