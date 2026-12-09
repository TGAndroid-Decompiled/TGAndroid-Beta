package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final xe5 b;

    public wd5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                xe5Var.K1.setVisibility(4);
                xe5Var.L1.setVisibility(4);
                xe5Var.J1.setVisibility(4);
                return;
            default:
                xe5Var.W1 = null;
                return;
        }
    }
}
