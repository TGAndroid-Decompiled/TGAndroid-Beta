package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xy9 extends AnimatorListenerAdapter {
    public final byte a;
    public final dz9 b;

    public xy9(dz9 dz9Var, byte b) {
        this.a = b;
        this.b = dz9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dz9 dz9Var = this.b;
        switch (b) {
            case 0:
                dz9Var.Y = null;
                return;
            case 1:
                dz9Var.V = null;
                return;
            default:
                dz9Var.p0 = null;
                return;
        }
    }
}
