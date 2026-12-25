package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final bn5 b;

    public wm5(bn5 bn5Var, byte b) {
        this.a = b;
        this.b = bn5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn5 bn5Var = this.b;
        switch (b) {
            case 0:
                bn5Var.b.setVisibility(8);
                bn5Var.I = false;
                bn5Var.J = 0.0f;
                return;
            default:
                bn5Var.e.setVisibility(8);
                return;
        }
    }
}
