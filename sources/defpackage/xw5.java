package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xw5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yw5 b;

    public xw5(yw5 yw5Var, byte b) {
        this.a = b;
        this.b = yw5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yw5 yw5Var = this.b;
        switch (b) {
            case 0:
                yw5Var.e.W1 = null;
                yw5Var.requestLayout();
                return;
            default:
                yw5Var.e.W1 = null;
                yw5Var.a = false;
                return;
        }
    }
}
