package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xg8 b;

    public wg8(xg8 xg8Var, byte b) {
        this.a = b;
        this.b = xg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg8 xg8Var = this.b;
        switch (b) {
            case 0:
                xg8Var.a.n.setVisibility(8);
                return;
            default:
                xg8Var.a.h.setVisibility(8);
                return;
        }
    }
}
