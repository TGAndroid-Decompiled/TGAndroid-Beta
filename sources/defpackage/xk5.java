package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yl5 b;

    public xk5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.N1.setVisibility(4);
                yl5Var.O1.setVisibility(4);
                yl5Var.M1.setVisibility(4);
                return;
            default:
                yl5Var.Z1 = null;
                return;
        }
    }
}
