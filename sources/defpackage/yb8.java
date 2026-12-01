package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yb8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bc8 b;

    public yb8(bc8 bc8Var, byte b) {
        this.a = b;
        this.b = bc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bc8 bc8Var = this.b;
        switch (b) {
            case 0:
                bc8Var.s1 = null;
                return;
            default:
                bc8Var.t1 = null;
                return;
        }
    }
}
