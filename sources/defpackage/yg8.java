package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ah8 b;

    public yg8(ah8 ah8Var, byte b) {
        this.a = b;
        this.b = ah8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ah8 ah8Var = this.b;
        switch (b) {
            case 0:
                ah8Var.s = null;
                return;
            default:
                ah8Var.w = null;
                return;
        }
    }
}
