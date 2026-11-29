package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x98 extends AnimatorListenerAdapter {
    public final byte a;
    public final aa8 b;

    public x98(aa8 aa8Var, byte b) {
        this.a = b;
        this.b = aa8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aa8 aa8Var = this.b;
        switch (b) {
            case 0:
                aa8Var.w1 = null;
                return;
            default:
                aa8Var.x1 = null;
                return;
        }
    }
}
