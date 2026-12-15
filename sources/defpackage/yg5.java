package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final dh5 b;

    public yg5(dh5 dh5Var, byte b) {
        this.a = b;
        this.b = dh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dh5 dh5Var = this.b;
        switch (b) {
            case 0:
                dh5Var.b.setVisibility(8);
                dh5Var.F = false;
                dh5Var.G = 0.0f;
                return;
            default:
                dh5Var.e.setVisibility(8);
                return;
        }
    }
}
