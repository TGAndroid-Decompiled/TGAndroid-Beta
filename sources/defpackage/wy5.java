package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wy5 extends AnimatorListenerAdapter {
    public final byte a;
    public final xy5 b;

    public wy5(xy5 xy5Var, byte b) {
        this.a = b;
        this.b = xy5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xy5 xy5Var = this.b;
        switch (b) {
            case 0:
                xy5Var.e.T1 = null;
                xy5Var.requestLayout();
                return;
            default:
                xy5Var.e.T1 = null;
                xy5Var.a = false;
                return;
        }
    }
}
