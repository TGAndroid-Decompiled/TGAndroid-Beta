package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ze8 extends AnimatorListenerAdapter {
    public final byte a;
    public final cf8 b;

    public ze8(cf8 cf8Var, byte b) {
        this.a = b;
        this.b = cf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cf8 cf8Var = this.b;
        switch (b) {
            case 0:
                cf8Var.s1 = null;
                return;
            default:
                cf8Var.t1 = null;
                return;
        }
    }
}
